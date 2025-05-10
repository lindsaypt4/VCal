package edu.vassar.cmpu203.astudio.model;

import android.content.Context;
import android.util.Log;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages the storage and retrieval of organizations and events.
 * Provides access to created and subscribed events, handles CRUD operations,
 * and loads data from CSV resources.
 */
public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();
    private static final List<Event> createdEvents = Collections.synchronizedList(new ArrayList<>());
    private static final List<Organization> subscribedOrgs = new ArrayList<>();

    /**
     * Adds an event to the list of created events.
     *
     * @param event The event to add.
     */
    public static void addCreatedEvent(Event event) {
        createdEvents.add(event);
    }

    /**
     * Retrieves a list of all events created through the event planner.
     *
     * @return A list of created events.
     */
    public static List<Event> getCreatedEvents() {
        return new ArrayList<>(createdEvents);
    }

    /**
     * Retrieves a list of events from all subscribed organizations, sorted by date and time.
     *
     * @return A list of subscribed events.
     */
    public static List<Event> getSubscribedEvents() {
        Set<Event> events = new HashSet<>();
        for (Organization org : subscribedOrgs) {
            events.addAll(org.getEvents());
        }

        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
        return eventList;
    }

    /**
     * Retrieves an organization by name.
     *
     * @param orgName The name of the organization.
     * @return The organization object, or null if not found.
     */
    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    /**
     * Adds an organization to the database.
     *
     * @param organization The organization to add.
     */
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    /**
     * Retrieves a list of all organizations sorted alphabetically.
     *
     * @return An unmodifiable list of all organizations.
     */
    public static List<Organization> getAllOrganizations() {
        List<Organization> orgList = new ArrayList<>(organizationMap.values());
        orgList.sort(Comparator.comparing(Organization::getName));
        return Collections.unmodifiableList(orgList);
    }

    /**
     * Adds an organization to the list of subscribed organizations if not already present.
     *
     * @param org The organization to subscribe to.
     */
    public static void addSubscribedOrg(Organization org) {
        if (org != null && !subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    /**
     * Removes an organization from the list of subscribed organizations.
     *
     * @param org The organization to remove.
     */
    public static void removeSubscribedOrg(Organization org) {
        subscribedOrgs.remove(org);
    }

    /**
     * Retrieves a list of all subscribed organizations.
     *
     * @return A list of subscribed organizations.
     */
    public static List<Organization> getSubscribedOrgs() {
        return new ArrayList<>(subscribedOrgs);
    }

    /**
     * Loads organization data from the CSV file in raw resources.
     * Clears the existing data before importing.
     *
     * @param context The application context used to access resources.
     */
    public static void loadDatabase(Context context) {
        organizationMap.clear();
        try {
            OrgCSVImporter.importFromCSV(context);
            Log.d("OrgDatabase", "Database loaded successfully.");
        } catch (Exception e) {
            Log.e("OrgDatabase", "Failed to load database", e);
        }
    }

    /**
     * Replaces an existing event with an updated version across all relevant lists.
     *
     * @param oldEvent     The event to be replaced.
     * @param updatedEvent The new event object.
     */
    public static void updateCreatedEvent(Event oldEvent, Event updatedEvent) {
        if (oldEvent == null || updatedEvent == null) return;

        for (int i = 0; i < createdEvents.size(); i++) {
            Event existingEvent = createdEvents.get(i);
            if (existingEvent.equals(oldEvent)) {
                createdEvents.set(i, updatedEvent);
                break;
            }
        }

        Organization oldOrg = oldEvent.getOrganization();
        if (oldOrg != null) {
            oldOrg.getEvents().remove(oldEvent);
        }

        Organization newOrg = updatedEvent.getOrganization();
        if (newOrg != null && !newOrg.getEvents().contains(updatedEvent)) {
            newOrg.addEvent(updatedEvent);
        }

        for (Organization subscribedOrg : subscribedOrgs) {
            subscribedOrg.getEvents().removeIf(e -> e.equals(oldEvent));
            if (subscribedOrg.getName().equals(newOrg.getName())
                    && !subscribedOrg.getEvents().contains(updatedEvent)) {
                subscribedOrg.addEvent(updatedEvent);
            }
        }
    }

    /**
     * Deletes an event from all event lists and its associated organization.
     *
     * @param event The event to delete.
     */
    public static void deleteEvent(Event event) {
        if (event == null) return;

        createdEvents.removeIf(e -> e.getTitle().equals(event.getTitle()));

        Organization org = event.getOrganization();
        if (org != null) {
            org.removeEvent(event);
        }

        for (Organization subscribedOrg : subscribedOrgs) {
            if (subscribedOrg.getName().equals(event.getOrganization().getName())) {
                subscribedOrg.removeEvent(event);
            }
        }
    }

    /**
     * Searches for an event by its title (case-insensitive).
     *
     * @param title The title of the event.
     * @return The matching event, or null if not found.
     */
    public static Event getEventByTitle(String title) {
        if (title == null) return null;

        String searchTitle = title.trim().toLowerCase();

        for (Event e : createdEvents) {
            if (e.getTitle() != null && e.getTitle().trim().toLowerCase().equals(searchTitle)) {
                return e;
            }
        }

        for (Organization org : organizationMap.values()) {
            for (Event e : org.getEvents()) {
                if (e.getTitle() != null && e.getTitle().trim().toLowerCase().equals(searchTitle)) {
                    return e;
                }
            }
        }

        return null;
    }

    /**
     * Retrieves all events, both created and subscribed, sorted by date and time.
     *
     * @return A list of all events.
     */
    public static List<Event> getAllEvents() {
        Set<Event> events = new HashSet<>(createdEvents);
        for (Organization org : subscribedOrgs) {
            events.addAll(org.getEvents());
        }

        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
        return eventList;
    }
}
