// Holds the details of one flight (one row of the flights table)
public class Flight {
    String flightNo;
    String airline;
    String source;
    String destination;
    double price;
    int delayMinutes;

    public Flight(String flightNo, String airline, String source,
                  String destination, double price, int delayMinutes) {
        this.flightNo = flightNo;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.delayMinutes = delayMinutes;
    }

    // A flight counts as delayed if it is more than 15 minutes late
    public boolean isDelayed() {
        return delayMinutes > 15;
    }
}
