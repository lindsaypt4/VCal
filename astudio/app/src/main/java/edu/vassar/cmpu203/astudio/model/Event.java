package edu.vassar.cmpu203.astudio.model;


/**
 * Represents an event that is added to the event database
 */
public class Event {
    private String title;
    private String organization;
    private String location;
    private String date;
    private String time;


    // Constructor
    public Event(String title, String organization, String location, String date, String time) {
        this.title = title;
        this.organization = organization;
        this.location = location;
        this.date = date;
        this.time = time;
    }


    // Getters
    public String getTitle() {
        return title;
    }


    public String getOrganization() {
        return organization;
    }


    public String getLocation() {
        return location;
    }


    public String getDate() {
        return date;
    }


    public String getTime() {
        return time;
    }


    // Corrected getEventTitle method
    public String getEventTitle() {
        return title;
    }
}

