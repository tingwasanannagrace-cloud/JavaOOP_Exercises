package travelbooking;

public class TravelBookingmain {
    public static void main(String[] args) {
        TravelBooking tb = new TravelBooking();

        
        tb.searchFlights();
        tb.searchHotels();

        
        tb.bookReservation("Felipa Tingwasan", "Flight", "Flight101", "2025-10-25");
        tb.bookReservation("Fernando Tingwasan", "Hotel", "Hotel Paradise", "2025-11-01");

        
        tb.showAllReservations();

        tb.cancelReservation("Felipa Tingwasan", "Flight101");

        
        tb.showAllReservations();
    }
}
    

