package event;

import java.time.LocalDate;

public class Event {
     private String eventName;
    private LocalDate date;
    private String location;


    public Event(String eventName, LocalDate date, String location) {
        this.eventName = eventName;
        this.date = date;
        this.location = location;
    }

  
    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

  
    public void displayEventDetails() {
        System.out.println("Event Name: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
    }

    public boolean isConflict(Event otherEvent) {
        return this.date.equals(otherEvent.getDate()) &&
               this.location.equalsIgnoreCase(otherEvent.getLocation());
    }
}
    