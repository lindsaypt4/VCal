package edu.vassar.cmpu203.astudio.model;

/**
 * Represents an event for an organization.
 */
public class Event {

    private Organization organization;
    private String title;
    private String description;
    private String location;
    private String date;
    private String time;

    public Event(Organization organization, String title, String description, String location, String date, String time) {
        this.organization = organization;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    // Getters and setters for all fields
    public Organization getOrganization() {
        return organization;
    }


    public String getTitle() {
        return title;
    }


    public String getDescription() {
        return description;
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

}
