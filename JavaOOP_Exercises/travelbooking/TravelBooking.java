package travelbooking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class TravelBooking {
    private List<String> flights;
    private List<String> hotels;
    private List<Reservation> reservations;

   
    public TravelBooking() {
        flights = new ArrayList<>(Arrays.asList("Flight101", "Flight202", "Flight303"));
        hotels = new ArrayList<>(Arrays.asList("Hotel Paradise", "Mountain View Inn", "City Center Lodge"));
        reservations = new ArrayList<>();
    }

   
    public List<String> getFlights() { return flights; }
    public void setFlights(List<String> flights) { this.flights = flights; }

    public List<String> getHotels() { return hotels; }
    public void setHotels(List<String> hotels) { this.hotels = hotels; }

    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    

    public void searchFlights() {
        System.out.println("✈️ Available Flights:");
        for (String flight : flights) {
            System.out.println("- " + flight);
        }
    }

    public void searchHotels() {
        System.out.println("Available Hotels:");
        for (String hotel : hotels) {
            System.out.println("- " + hotel);
        }
    }

    public void bookReservation(String customer, String type, String name, String date) {
        Reservation r = new Reservation(customer, type, name, date);
        reservations.add(r);
        System.out.println(" Booking successful: " + r);
    }

    public void cancelReservation(String customerName, String name) {
        boolean found = false;
        Iterator<Reservation> iterator = reservations.iterator();
        while (iterator.hasNext()) {
            Reservation r = iterator.next();
            if (r.getCustomerName().equalsIgnoreCase(customerName) && r.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                found = true;
                System.out.println("Reservation canceled: " + r);
                break;
            }
        }
        if (!found) {
            System.out.println(" No reservation found for " + customerName + " and " + name);
        }
    }

    public void showAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println(" No current reservations.");
        } else {
            System.out.println(" All Reservations:");
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }
}

    

