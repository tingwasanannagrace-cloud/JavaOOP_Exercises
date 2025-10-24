package airplane;

public class Airplane {
    private String flightNumber;
    private String destination;
    private String departureTime;
    private boolean delayed;

    public Airplane(String flightNumber, String destination, String departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;
    }

   
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public boolean isDelayed() { return delayed; }
    public void setDelayed(boolean delayed) { this.delayed = delayed; }

   
    public void checkFlightStatus() {
        if (delayed)
            System.out.println("Flight " + flightNumber + " is delayed.");
        else
            System.out.println("Flight " + flightNumber + " is on time.");
    }

    public void delayFlight() {
        delayed = true;
        System.out.println("Flight " + flightNumber + " has been delayed.");
    }
}

    

