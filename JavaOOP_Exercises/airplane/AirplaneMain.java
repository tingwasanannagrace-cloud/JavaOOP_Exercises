package airplane;

public class AirplaneMain {
    public static void main(String[] args) {
        Airplane plane = new Airplane("AI123", "Korea", "10:00 AM");
        plane.checkFlightStatus();
        plane.delayFlight();
        plane.checkFlightStatus();
    }
}
    
