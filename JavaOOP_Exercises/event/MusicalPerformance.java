package event;

import java.time.LocalDate;
import java.util.List;

public class MusicalPerformance extends Event {
     private List<String> performerList;


    public MusicalPerformance(String eventName, LocalDate date, String location, List<String> performerList) {
        super(eventName, date, location);
        this.performerList = performerList;
    }


    public List<String> getPerformerList() {
        return performerList;
    }

    public void setPerformerList(List<String> performerList) {
        this.performerList = performerList;
    }

    @Override
    public void displayEventDetails() {
        super.displayEventDetails();
        System.out.println("Performers: ");
        for (String performer : performerList) {
            System.out.println("- " + performer);
        }
    }
}
    

