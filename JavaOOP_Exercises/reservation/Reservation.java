package reservation;

import java.time.LocalDate;

public class Reservation {
    private String reservationID;
    private String customerName;
    private LocalDate date;
    private String status; // e.g., Confirmed, Cancelled

    public Reservation(String reservationID, String customerName, LocalDate date) {
        this.reservationID = reservationID;
        this.customerName = customerName;
        this.date = date;
        this.status = "Confirmed"; // default status
    }

    // Getters and setters
    public String getReservationID() {
        return reservationID;
    }

    public void setReservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public void checkStatus() {
        System.out.println("Reservation Status: " + status);
    }

 
    public void modifyReservation(LocalDate newDate) {
        this.date = newDate;
        System.out.println("Reservation date updated to: " + newDate);
    }

    public void displayReservationInfo() {
        System.out.println("Reservation ID: " + reservationID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}
    

