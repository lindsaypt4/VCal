package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;
import java.util.List;

public class EventDatabase {

    /**
     * Initialize list of events
     */
    private List<Event> eventList;

    /**
     * Method creates new array list for event list
     */

    public EventDatabase() {
        eventList = new ArrayList<>();
    }

    /**
     * Adds event to the eventList (database)
     */
    public void addEvent(Event event) {
        eventList.add(event);
    }

    /**
     * Getter method for EventList
     */
    public List<Event> getEventList() {
        return eventList;
    }
}
