package edu.vassar.cmpu203.astudio.model;

public class Event {
    private Organization organization;  // Organization as the first parameter
    private String title;
    private String location;
    private String description;

    private String date;
    private String time;

    public Event(Organization organization, String title, String location, String date, String time, String description) {
        this.organization = organization;
        this.title = title;
        this.location = location;
        this.description = description;
        this.date = date;
        this.time = time;
    }

    public Organization getOrganization() {
        return organization;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

}
