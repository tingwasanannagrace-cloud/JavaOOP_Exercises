package reservation;

import java.time.LocalDate;

public class RailwayReservation extends Reservation {
    private String seatNumber;

    public RailwayReservation(String reservationID, String customerName, LocalDate date, String seatNumber) {
        super(reservationID, customerName, date);
        this.seatNumber = seatNumber;
    }

  
    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public void displayReservationInfo() {
        super.displayReservationInfo();
        System.out.println("Seat Number: " + seatNumber);
    }
}

