// Holds the totals of one airline
public class AirlineStats {
    String airline;
    int totalFlights;
    int delayedFlights;
    double totalPrice;

    public AirlineStats(String airline) {
        this.airline = airline;
    }

    // Add one flight into the totals
    public void addFlight(Flight f) {
        totalFlights++;
        totalPrice += f.price;
        if (f.isDelayed()) {
            delayedFlights++;
        }
    }

    // Percentage of flights that were delayed
    public double getDelayRate() {
        return delayedFlights * 100.0 / totalFlights;
    }

    public double getAveragePrice() {
        return totalPrice / totalFlights;
    }
}
