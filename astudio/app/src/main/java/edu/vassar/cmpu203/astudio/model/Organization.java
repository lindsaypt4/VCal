package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Organization {
    private String name;
    private Map<String, Event> events = new HashMap<>();

    public Organization(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addEvent(Event event) {
        events.put(event.getTitle(), event); // Use event title as the key
    }

    public ArrayList<Event> getEvents() {
        return new ArrayList<>(events.values());
    }
}
