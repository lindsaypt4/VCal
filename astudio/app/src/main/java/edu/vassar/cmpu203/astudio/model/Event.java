package edu.vassar.cmpu203.astudio.model;
import java.io.Serializable;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents an event for an organization.
 */
public class Event implements Serializable{

    private Organization organization;
    private String title;
    private String description;
    private String location;
    private LocalDate date;
    private LocalTime time;

    // Constructor that accepts LocalDate and LocalTime directly
    public Event(Organization organization, String title, String description, String location, LocalDate date, LocalTime time) {
        this.organization = organization;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    // Getters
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


}
