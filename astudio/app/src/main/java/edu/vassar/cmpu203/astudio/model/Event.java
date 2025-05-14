package edu.vassar.cmpu203.astudio.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents an event associated with an organization.
 * Contains details such as title, description, location, date, and time.
 */
public class Event implements Serializable {

    private Organization organization;
    private String title;
    private String description;
    private String location;
    private LocalDate date;
    private LocalTime time;

    /**
     * Constructs an Event with the specified details.
     *
     * @param organization The organization hosting the event.
     * @param title        The title of the event.
     * @param description  A description of the event.
     * @param location     The location where the event will be held.
     * @param date         The date of the event.
     * @param time         The time the event will start.
     */
    public Event(Organization organization, String title, String description, String location, LocalDate date, LocalTime time) {
        this.organization = organization;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    // Getters and setters...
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

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getId() {
        return title + "_" + date.toString() + "_" + time.toString();
    }

    /**
     * Converts the Event to a Map for Firestore.
     *
     * @return a map representation of the Event.
     */
    public Map<String, Object> toMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("organizationName", organization.getName());  // Storing only the name of the organization
        data.put("title", title);
        data.put("description", description);
        data.put("location", location);
        data.put("date", date.toString());  // Store date as a string
        data.put("time", time.toString());  // Store time as a string
        return data;
    }

    /**
     * Converts a Map into an Event object.
     *
     * @param map a map representation of the Event.
     * @return the Event object.
     */
    public static Event fromMap(Map<String, Object> map) {
        String orgName = (String) map.get("organizationName");  // Only the organization name is stored
        Organization org = new Organization(orgName);  // You can modify this to fetch the full organization details

        String title = (String) map.get("title");
        String description = (String) map.get("description");
        String location = (String) map.get("location");

        LocalDate date = LocalDate.parse((String) map.get("date"));
        LocalTime time = LocalTime.parse((String) map.get("time"));

        return new Event(org, title, description, location, date, time);
    }
}
