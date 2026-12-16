import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// The menu of the application
public class Main {
    static Scanner sc = new Scanner(System.in);
    static FlightDAO dao = new FlightDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== AIRLINE PERFORMANCE ANALYSIS SYSTEM =====");
            System.out.println();
            System.out.println("1. View all flights");
            System.out.println();
            System.out.println("2. Rank airlines by punctuality");
            System.out.println();
            System.out.println("3. Rank airlines by ticket price");
            System.out.println();
            System.out.println("4. Search an airline");
            System.out.println();
            System.out.println("5. Find cheapest flights on a route");
            System.out.println();
            System.out.println("6. Add Flight Experience");
            System.out.println();
            System.out.println("7. Exit");
            System.out.println();
            String choice = readText("Enter your choice: ");
            System.out.println();

            try {
                switch (choice) {
                    case "1": viewFlights(); break;
                    case "2": rankByPunctuality(); break;
                    case "3": rankByPrice(); break;
                    case "4": searchAirline(); break;
                    case "5": searchRoute(); break;
                    case "6": addFlight(); break;
                    case "7":
                        System.out.println("Thank you!");
                        return;
                    default:
                        System.out.println("Invalid choice. Enter 1 to 7.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    static void viewFlights() throws SQLException {
        printFlights(dao.getAllFlights());
    }

    // Group the flights airline-wise using a HashMap
    static ArrayList<AirlineStats> getAirlineStats() throws SQLException {
        HashMap<String, AirlineStats> map = new HashMap<>();

        for (Flight f : dao.getAllFlights()) {
            String key = f.airline.toLowerCase();
            if (!map.containsKey(key)) {
                map.put(key, new AirlineStats(f.airline));
            }
            map.get(key).addFlight(f);
        }
        return new ArrayList<>(map.values());
    }

    // Lowest delay rate first. If equal, the cheaper airline comes first.
    static void rankByPunctuality() throws SQLException {
        ArrayList<AirlineStats> list = getAirlineStats();
        DSAUtils.mergeSort(list, (a, b) -> {
            int result = Double.compare(a.getDelayRate(), b.getDelayRate());
            if (result != 0) {
                return result;
            }
            return Double.compare(a.getAveragePrice(), b.getAveragePrice());
        });
        System.out.println("\nMost punctual airlines first:");
        printPunctualityStats(list);
    }
    static void printPunctualityStats(ArrayList<AirlineStats> list) {
        System.out.printf("%-5s %-12s %8s %12s%n",
                "Rank", "Airline", "Flights", "Delay Rate");
        int rank = 1;
        for (AirlineStats s : list) {
            System.out.printf("%-5d %-12s %8d %11.1f%%%n",
                    rank++, s.airline, s.totalFlights, s.getDelayRate());
        }
    }

    // Lowest average price first
    static void rankByPrice() throws SQLException {
        ArrayList<AirlineStats> list = getAirlineStats();
        DSAUtils.mergeSort(list, (a, b) ->
                Double.compare(a.getAveragePrice(), b.getAveragePrice()));
        System.out.println("\nMost affordable airlines first:");
        printStats(list);
    }

    static void searchAirline() throws SQLException {
        String name = readText("Enter airline name: ");
        ArrayList<AirlineStats> list = getAirlineStats();

        // Binary search needs a sorted list, so sort by name first
        DSAUtils.mergeSort(list, (a, b) -> a.airline.compareToIgnoreCase(b.airline));
        int index = DSAUtils.binarySearch(list, name);

        if (index == -1) {
            System.out.println("Airline not found.");
        } else {
            AirlineStats s = list.get(index);
            System.out.println("\nAirline        : " + s.airline);
            System.out.println("Total flights  : " + s.totalFlights);
            System.out.println("Delayed flights: " + s.delayedFlights);
            System.out.printf("Delay rate     : %.1f%%%n", s.getDelayRate());
            System.out.printf("Average price  : Rs. %.2f%n", s.getAveragePrice());
        }
    }

    // Linear search: check every flight and keep the ones on this route
    static void searchRoute() throws SQLException {
        String source = readText("Enter source city: ");
        String destination = readText("Enter destination city: ");
        ArrayList<Flight> matches = new ArrayList<>();

        for (Flight f : dao.getAllFlights()) {
            if (f.source.equalsIgnoreCase(source)
                    && f.destination.equalsIgnoreCase(destination)) {
                matches.add(f);
            }
        }

        if (matches.isEmpty()) {
            System.out.println("No flights found on this route.");
        } else {
            DSAUtils.mergeSort(matches, (a, b) -> Double.compare(a.price, b.price));
            printFlights(matches);
        }
    }

    static void addFlight() throws SQLException {
        String flightNo = readText("Flight number: ").toUpperCase();
        String airline = readText("Airline name: ");
        String source = readText("Source city: ");
        String destination = readText("Destination city: ");

        if (flightNo.isEmpty() || airline.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {
            System.out.println("Fields cannot be empty. Flight not added.");
            return;
        }

        try {
            double price = Double.parseDouble(readText("Ticket price: "));
            int delay = Integer.parseInt(readText("Delay in minutes (0 if on time): "));

            if (!(price > 0) || delay < 0) {
                System.out.println("Price must be above 0 and delay cannot be negative.");
                return;
            }

            dao.addFlight(new Flight(flightNo, airline, source, destination, price, delay));
            System.out.println("Flight added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number. Flight not added.");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This flight number already exists.");
        }
    }

    static String readText(String message) {
        System.out.print(message);
        if (!sc.hasNextLine()) {
            System.exit(0); // input was closed
        }
        return sc.nextLine().trim();
    }

    static void printFlights(ArrayList<Flight> flights) {
        System.out.printf("%n%-8s %-12s %-11s %-11s %9s %7s%n",
                "Flight", "Airline", "From", "To", "Price", "Delay");
        for (Flight f : flights) {
            System.out.printf("%-8s %-12s %-11s %-11s %9.0f %7d%n",
                    f.flightNo, f.airline, f.source, f.destination,
                    f.price, f.delayMinutes);
        }
    }

    static void printStats(ArrayList<AirlineStats> list) {
        System.out.printf("%-5s %-12s %8s %12s %12s%n",
                "Rank", "Airline", "Flights", "Delay Rate", "Avg Price");
        int rank = 1;
        for (AirlineStats s : list) {
            System.out.printf("%-5d %-12s %8d %11.1f%% %12.2f%n",
                    rank++, s.airline, s.totalFlights,
                    s.getDelayRate(), s.getAveragePrice());
        }
    }
}
