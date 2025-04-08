import java.util.*;

public class SampleDataBase {
    ArrayList<Event> eventMap;
    public void addEvent(Event event) {
        eventMap.add(event);
    }

    public SampleDataBase() {
        eventTest();
    }

    public ArrayList<Event> getEvents() {
        return eventMap;
    }

    public void eventTest() {
        // Create a HashMap to store organizations and their events
        eventMap = new ArrayList<Event>();

        // Adding sample events for three organizations
        eventMap.add(
                new Event("Coding Club", "Hackathon", "Sanders Classroom", "March 25", "12:00 PM")
        );

        eventMap.add(new Event("Coding Club", "Java workshop", "Sanders Classroom", "March 29", "4:00 PM"));

        eventMap.add(
                new Event("Music Society", "Jazz Night", "Aula", "April 1", "4:00 PM"));

        eventMap.add(new Event("Music Society", "Karaoke Night", "Skinner", "April 4", "12:30 PM"));

    }
}
