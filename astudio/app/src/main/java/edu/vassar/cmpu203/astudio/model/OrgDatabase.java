package edu.vassar.cmpu203.astudio.model;

import android.content.Context;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Class for managing student organizations and their events.
 * Provides access and modification methods for organizations, events, subscriptions, and data loading.
 */
public class OrgDatabase {

    /**
     * Map storing organizations by their name.
     */
    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();

    /**
     * List of events created by the user.
     */
    private static final List<Event> createdEvents = Collections.synchronizedList(new ArrayList<>());

    /**
     * List of organizations the user is subscribed to.
     */
    private static final List<Organization> subscribedOrgs = new ArrayList<>();

    /**
     * Flag to prevent reloading sample data more than once.
     */
    private static boolean isSampleDataLoaded = false;

    /**
     * Adds an organization to the database.
     *
     * @param organization The organization to add.
     */
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    /**
     * Retrieves an organization by its name.
     *
     * @param orgName The name of the organization.
     * @return The corresponding Organization object, or null if not found.
     */
    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    /**
     * @return List of all organizations in the database.
     */
    public static List<Organization> getAllOrganizations() {
        List<Organization> orgList = new ArrayList<>(organizationMap.values());
        orgList.sort(Comparator.comparing(Organization::getName));
        return Collections.unmodifiableList(orgList);
    }

    /**
     * Adds an organization to the user's list of subscribed organizations.
     *
     * @param org The organization to subscribe to.
     */
    public static void addSubscribedOrg(Organization org) {
        if (org != null && !subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    /**
     * Removes an organization from the user's subscribed list.
     *
     * @param org The organization to unsubscribe from.
     */
    public static void removeSubscribedOrg(Organization org) {
        subscribedOrgs.remove(org);
    }

    /**
     * @return A list of organizations the user is currently subscribed to.
     */
    public static List<Organization> getSubscribedOrgs() {
        return new ArrayList<>(subscribedOrgs);
    }

    /**
     * Adds an event to the list of created events.
     *
     * @param event The event to add.
     */
    public static void addCreatedEvent(Event event) {
        createdEvents.add(event);
    }

    /**
     * Gets all created events associated with a specific organization.
     *
     * @param orgName The organization's name.
     * @return A list of matching events.
     */
    public static List<Event> getCreatedEventsForOrg(String orgName) {
        List<Event> filtered = new ArrayList<>();
        for (Event e : createdEvents) {
            if (e.getOrganization().getName().equals(orgName)) {
                filtered.add(e);
            }
        }
        return filtered;
    }

    /**
     * @return A list of events from organizations the user is subscribed to, sorted by date and time.
     */
    public static List<Event> getSubscribedEvents() {
        Set<String> subscribedOrgNames = new HashSet<>();
        for (Organization org : subscribedOrgs) {
            subscribedOrgNames.add(org.getName());
        }

        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : getAllEvents()) {
            if (event.getOrganization() != null && subscribedOrgNames.contains(event.getOrganization().getName())) {
                filteredEvents.add(event);
            }
        }

        filteredEvents.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
        return filteredEvents;
    }

    /**
     * @return A list of all events, both created and from subscribed organizations.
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

    /**
     * Searches for an event by its title.
     *
     * @param title The event title to search for.
     * @return The matching Event, or null if none found.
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
     * Deletes an event from the created list and from the associated organization.
     *
     * @param event The event to delete.
     */
    public static void deleteEvent(Event event) {
        if (event == null) return;

        createdEvents.removeIf(e -> e.equals(event));

        if (event.getOrganization() != null) {
            event.getOrganization().removeEvent(event);
        }

        for (Organization org : subscribedOrgs) {
            if (org.getName().equals(event.getOrganization().getName())) {
                org.removeEvent(event);
            }
        }
    }

    /**
     * Loads sample and CSV-imported organization data into the database.
     *
     * @param context Android context for file access.
     */
    public static void loadDatabase(Context context) {
        organizationMap.clear();

        // Uncomment to load the sample database
        // Comment again to prevent app from retrieving data
        if (!isSampleDataLoaded) {
            loadSampleData();
            isSampleDataLoaded = true;
        }

        OrgCSVImporter.importFromCSV(context);
    }


    /**
     * Populates the database with a set of sample organizations and events.
     */
    private static void loadSampleData() {
        Organization aircapella = new Organization("Aircapella");
        Organization bsu = new Organization("BSU");
        Organization contrast = new Organization("Contrast");
        Organization hype = new Organization("HYPE");

        OrgDatabase.addOrganization(aircapella);
        OrgDatabase.addOrganization(bsu);
        OrgDatabase.addOrganization(contrast);
        OrgDatabase.addOrganization(hype);

        OrgDatabase.addCreatedEvent(Event.createNew(aircapella, "AirCappella Concert", "Join us for a night of whistling music!", "Chicago 231", LocalDate.of(2025, 5, 20), LocalTime.of(19, 0)));
        OrgDatabase.addCreatedEvent(Event.createNew(bsu, "Black History Month Celebration", "A night of performances and speakers celebrating Black culture and history.", "CCMPR", LocalDate.of(2025, 5, 12), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(Event.createNew(contrast, "Annual Fashion Show", "Come see the latest trends in Vassar's fashion!", "The Loeb", LocalDate.of(2025, 5, 14), LocalTime.of(21, 0)));
        OrgDatabase.addCreatedEvent(Event.createNew(hype, "Hip-Hop on the Quad", "Outdoor dance performance showcasing original choreography of hip-hop.", "Residential Quad", LocalDate.of(2025, 5, 15), LocalTime.of(16, 0)));
        OrgDatabase.addCreatedEvent(Event.createNew(hype, "Intro to Hip-Hop Workshop", "A beginner-friendly hip-hop class for anyone interested in learning the basics of dance.", "Kenyon Hall Studio 2", LocalDate.of(2025, 5, 13), LocalTime.of(17, 0)));
    }
}
