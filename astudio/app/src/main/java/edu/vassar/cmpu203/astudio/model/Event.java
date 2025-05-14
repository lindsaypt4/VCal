package edu.vassar.cmpu203.astudio.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Represents an event associated with an organization.
 * Contains details such as title, description, location, date, and time.
 */
public class Event implements Serializable {

    private final String id;  // Unique event ID (used as Firestore document ID)
    private Organization organization;
    private String title;
    private String description;
    private String location;
    private LocalDate date;
    private LocalTime time;

    /**
     * Constructs an Event with the specified details.
     */
    public Event(String id, Organization org, String title, String desc, String loc, LocalDate date, LocalTime time) {
        this.id = id;
        this.organization = org;
        this.title = title;
        this.description = desc;
        this.location = loc;
        this.date = date;
        this.time = time;
    }

    /**
     * Factory method for creating a new Event with a unique ID.
     */
    public static Event createNew(Organization org, String title, String desc, String loc, LocalDate date, LocalTime time) {
        String id = UUID.randomUUID().toString();
        return new Event(id, org, title, desc, loc, date, time);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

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

    /**
     * Converts the Event to a Map for Firestore.
     */
    public Map<String, Object> toMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("id", id);
        data.put("organizationName", organization.getName());
        data.put("title", title);
        data.put("description", description);
        data.put("location", location);
        data.put("date", date.toString());
        data.put("time", time.toString());
        return data;
    }

    /**
     * Creates an Event from Firestore data.
     */
    public static Event fromMap(Map<String, Object> map, String documentId) {
        String orgName = (String) map.get("organizationName");
        Organization org = new Organization(orgName);
        String title = (String) map.get("title");
        String description = (String) map.get("description");
        String location = (String) map.get("location");
        LocalDate date = LocalDate.parse((String) map.get("date"));
        LocalTime time = LocalTime.parse((String) map.get("time"));

        return new Event(documentId, org, title, description, location, date, time);
    }
}
