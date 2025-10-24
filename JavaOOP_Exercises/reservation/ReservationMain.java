package reservation;

import java.time.LocalDate;

public class ReservationMain {
    public static void main(String[] args) {
        ResortReservation resortRes = new ResortReservation("R001", "Alice Brown", LocalDate.of(2025, 12, 20), "101A");
        RailwayReservation railwayRes = new RailwayReservation("RR002", "Bob Green", LocalDate.of(2025, 12, 21), "S12");

        System.out.println("Resort Reservation Details:");
        resortRes.displayReservationInfo();
        resortRes.checkStatus();
        resortRes.modifyReservation(LocalDate.of(2025, 12, 22));
        System.out.println();

        System.out.println("Railway Reservation Details:");
        railwayRes.displayReservationInfo();
        railwayRes.checkStatus();
        railwayRes.modifyReservation(LocalDate.of(2025, 12, 23));

      
        railwayRes.setStatus("Cancelled");
        System.out.println("\nUpdated Railway Reservation Status:");
        railwayRes.checkStatus();
    }
}

