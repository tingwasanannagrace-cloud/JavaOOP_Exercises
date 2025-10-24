package event;

import java.time.LocalDate;
import java.util.Arrays;

public class EventMain {
    public static void main(String[] args) {
        Seminar seminar = new Seminar("Tech Seminar", LocalDate.of(2025, 11, 15), "Conference Hall A", 5);
        MusicalPerformance concert = new MusicalPerformance(
                "Jazz Night", LocalDate.of(2025, 11, 15), "Conference Hall A",
                Arrays.asList("John Doe", "Jane Smith", "The Jazz Band")
        );

        System.out.println("Seminar Details:");
        seminar.displayEventDetails();

        System.out.println("\nMusical Performance Details:");
        concert.displayEventDetails();

       
        if (seminar.isConflict(concert)) {
            System.out.println("\nConflict detected: Both events are scheduled on the same date and location.");
        } else {
            System.out.println("\nNo conflict in the event schedule.");
        }
    }
}
    

