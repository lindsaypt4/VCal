package edu.vassar.cmpu203.astudio.model;

/**
 * Represents an event that is added to the event database
 */
public class Event {

    private String orgName;
    private String eventTitle;
    private String description;
    private String location;
    private String day;
    private String time;

    /**
     * Creates an event with the given fields
     */
    public Event(String orgName, String eventTitle, String description, String location, String day, String time) {
        this.orgName = orgName;
        this.eventTitle = eventTitle;
        this.description = description;
        this.location = location;
        this.day = day;
        this.time = time;
    }

    /**
     * Returns all event fields
     */
    public String getOrgName() {
        return orgName;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return day;
    }

    public String getTime() {
        return time;
    }

    // Correct the getOrganization method to return orgName
    public String getOrganization() {
        return orgName;
    }
}
