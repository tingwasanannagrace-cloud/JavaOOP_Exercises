package reservation;

import java.time.LocalDate;

public class ResortReservation extends Reservation {
    private String roomNumber;

    public ResortReservation(String reservationID, String customerName, LocalDate date, String roomNumber) {
        super(reservationID, customerName, date);
        this.roomNumber = roomNumber;
    }

 
    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public void displayReservationInfo() {
        super.displayReservationInfo();
        System.out.println("Room Number: " + roomNumber);
    }
}
    

