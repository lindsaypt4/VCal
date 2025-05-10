package edu.vassar.cmpu203.astudio.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Organization implements Serializable {

    private String name;
    private String orgDescription;
    private Integer pin;
    private Map<String, Event> events = new HashMap<>();
    private boolean isSubscribed; // Add this field to track subscription

    // Constructor with just name
    public Organization(String name) {
        this.name = name;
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

    public Integer getPin() {
        return pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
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

    public void removeEvent(Event event) {
        events.remove(event.getTitle(), event);
    }

    // Override equals to check if two organizations are the same based on their name
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Organization that = (Organization) obj;
        return name.equals(that.name); // Compare based on name or any other identifying field
    }

    // Override hashCode to ensure consistency with equals
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0; // Use name (or the same field as equals)
    }
}
