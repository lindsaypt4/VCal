package model;

import java.util.ArrayList;

public class EventDatabase {

    private ArrayList<Event> events;

    //  Initializes event list
    public EventDatabase() {
        events = new ArrayList<>();
    }
    // Add new event to the list
    public void addEvent(Event event) {
        events.add(event);
    }
    // Returns list of all events stored in database
    public ArrayList<Event> getEvents() {
        return events;
    }
}
