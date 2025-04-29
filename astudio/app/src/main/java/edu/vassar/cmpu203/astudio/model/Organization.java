package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Organization {

    private String name;
    private String orgDescription;
    private Map<String, Event> events = new HashMap<>();
    private boolean isSubscribed; // Add this field to track subscription

    // Constructor with just name
    public Organization(String name) {
        this.name = name;
        this.isSubscribed = false; // Default subscription status is false
    }

    // Overloaded constructor with name and description
    public Organization(String name, String orgDescription) {
        this.name = name;
        this.orgDescription = orgDescription;
        this.isSubscribed = false; // Default subscription status is false
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for description
    public String getOrgDescription() {
        return orgDescription;
    }

    // Setter for description
    public void setOrgDescription(String orgDescription) {
        this.orgDescription = orgDescription;
    }

    // Getter for subscription status
    public boolean isSubscribed() {
        return isSubscribed;
    }

    // Setter for subscription status
    public void setSubscribed(boolean isSubscribed) {
        this.isSubscribed = isSubscribed;
    }

    // Add an event
    public void addEvent(Event event) {
        events.put(event.getTitle(), event); // Use event title as the key
    }

    // Get all events
    public ArrayList<Event> getEvents() {
        return new ArrayList<>(events.values());
    }
}
