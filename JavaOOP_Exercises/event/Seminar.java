package event;

import java.time.LocalDate;

public class Seminar extends Event {
    private int numberOfSpeakers;

   
    public Seminar(String eventName, LocalDate date, String location, int numberOfSpeakers) {
        super(eventName, date, location);
        this.numberOfSpeakers = numberOfSpeakers;
    }

  
    public int getNumberOfSpeakers() {
        return numberOfSpeakers;
    }

    public void setNumberOfSpeakers(int numberOfSpeakers) {
        this.numberOfSpeakers = numberOfSpeakers;
    }

    @Override
    public void displayEventDetails() {
        super.displayEventDetails();
        System.out.println("Number of Speakers: " + numberOfSpeakers);
    }
}
    
    



