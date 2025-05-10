package edu.vassar.cmpu203.astudio.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents an event for an organization, including title, description,
 * location, date, and time.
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

    /**
     * Gets the organization associated with this event.
     *
     * @return The organization.
     */
    public Organization getOrganization() {
        return organization;
    }

    /**
     * Gets the title of the event.
     *
     * @return The event title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the description of the event.
     *
     * @return The event description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the location of the event.
     *
     * @return The event location.
     */
    public String getLocation() {
        return location;
    }

    /**
     * Gets the date of the event.
     *
     * @return The event date.
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Gets the time of the event.
     *
     * @return The event time.
     */
    public LocalTime getTime() {
        return time;
    }

    /**
     * Sets the title of the event.
     *
     * @param title The new title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Sets the description of the event.
     *
     * @param description The new description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets the location of the event.
     *
     * @param location The new location.
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Sets the date of the event.
     *
     * @param date The new date.
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Sets the time of the event.
     *
     * @param time The new time.
     */
    public void setTime(LocalTime time) {
        this.time = time;
    }
}
