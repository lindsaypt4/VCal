package edu.vassar.cmpu203.astudio.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a student organization with a name, description, PIN,
 * list of events, and subscription status.
 */

public class Organization implements Serializable {

    private String name;
    private String orgDescription;
    private Integer pin;
    private Map<String, Event> events = new HashMap<>();
    private boolean isSubscribed;

    /**
     * Constructs an Organization with a given name.
     *
     * @param name The name of the organization.
     */

    public Organization(String name) {
        this.name = name;
        this.isSubscribed = false;
    }

    /**
     * Gets the name of the organization.
     *
     * @return The organization name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the description of the organization.
     *
     * @return The organization description.
     */
    public String getOrgDescription() {
        return orgDescription;
    }

    /**
     * Sets the description of the organization.
     *
     * @param orgDescription The new description.
     */

    public void setOrgDescription(String orgDescription) {
        this.orgDescription = orgDescription;
    }

    /**
     * Gets the PIN associated with the organization.
     *
     * @return The PIN number.
     */

    public Integer getPin() {
        return pin;
    }

    /**
     * Sets the PIN for the organization.
     *
     * @param pin The new PIN.
     */

    public void setPin(Integer pin) {
        this.pin = pin;
    }

    /**
     * Returns the subscription status of the organization.
     *
     * @return true if subscribed, false otherwise.
     */
    public boolean isSubscribed() {
        return isSubscribed;
    }

    /**
     * Sets the subscription status of the organization.
     *
     * @param isSubscribed true to subscribe, false to unsubscribe.
     */

    public void setSubscribed(boolean isSubscribed) {
        this.isSubscribed = isSubscribed;
    }

    /**
     * Adds an event to the organization based on event title
     *
     * @param event The event to add.
     */
    public void addEvent(Event event) {
        events.put(event.getTitle(), event);
    }

    /**
     * Retrieves all events for the organization.
     *
     * @return A list of all events.
     */
    public ArrayList<Event> getEvents() {
        return new ArrayList<>(events.values());
    }

    /**
     * Removes an event from the organization.
     *
     * @param event The event to remove.
     */

    public void removeEvent(Event event) {
        events.remove(event.getTitle(), event);
    }

    /**
     * Checks equality between two organizations based on their name.
     *
     * @param obj The object to compare.
     * @return true if the organizations have the same name, false otherwise.
     */

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Organization that = (Organization) obj;
        return name.equals(that.name);
    }

    /**
     * Generates a hash code for the organization based on its name.
     *
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
}
