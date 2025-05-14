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

    /** Map storing organizations by their name. */
    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();

    /** List of events created by the user. */
    private static final List<Event> createdEvents = Collections.synchronizedList(new ArrayList<>());

    /** List of organizations the user is subscribed to. */
    private static final List<Organization> subscribedOrgs = new ArrayList<>();

    /** Flag to prevent reloading sample data more than once. */
    private static boolean isSampleDataLoaded = false;

    /**
     * Adds an organization to the database.
     * @param organization The organization to add.
     */
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    /**
     * Retrieves an organization by its name.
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
     * @param org The organization to subscribe to.
     */
    public static void addSubscribedOrg(Organization org) {
        if (org != null && !subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    /**
     * Removes an organization from the user's subscribed list.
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
     * @param event The event to add.
     */
    public static void addCreatedEvent(Event event) {
        createdEvents.add(event);
    }

    /**
     * Gets all created events associated with a specific organization.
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
     * Searches for an event by its title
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
     * Deletes an event from the created list and from the associated organization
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
     * @param context Android context for file access.
     */
    public static void loadDatabase(Context context) {
        organizationMap.clear();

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
        Organization asianStudentsAlliance = new Organization("ASA");
        Organization barefootFireflies = new Organization("Barefoot Fireflies");
        Organization bigKidz = new Organization("Big K!dz");
        Organization camerata = new Organization("Camerata");
        Organization ceramicsClub = new Organization("Ceramics Club");
        Organization challahForHunger = new Organization("Challah For Hunger");
        Organization chineseStudentCommunity = new Organization("CSC");
        Organization choice = new Organization("CHOICE");
        Organization climbingTeam = new Organization("Climbing Team");
        Organization coalesceDanceEnsemble = new Organization("Coalesce");
        Organization hype = new Organization("HYPE");
        Organization portrait = new Organization("Portrait");
        Organization icedBrew = new Organization("Iced Brew");

        OrgDatabase.addOrganization(asianStudentsAlliance);
        OrgDatabase.addOrganization(barefootFireflies);
        OrgDatabase.addOrganization(bigKidz);
        OrgDatabase.addOrganization(camerata);
        OrgDatabase.addOrganization(ceramicsClub);
        OrgDatabase.addOrganization(challahForHunger);
        OrgDatabase.addOrganization(chineseStudentCommunity);
        OrgDatabase.addOrganization(choice);
        OrgDatabase.addOrganization(climbingTeam);
        OrgDatabase.addOrganization(coalesceDanceEnsemble);
        OrgDatabase.addOrganization(hype);
        OrgDatabase.addOrganization(portrait);
        OrgDatabase.addOrganization(icedBrew);

        OrgDatabase.addCreatedEvent(new Event(asianStudentsAlliance, "ASA Cultural Night", "A celebration of Asian culture with performances and food", "Vassar Auditorium", LocalDate.of(2025, 5, 18), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(new Event(barefootFireflies, "Barefoot Fireflies Performance", "A circus performance featuring juggling, fire spinning, and acro-balancing", "Quad Stage", LocalDate.of(2025, 5, 15), LocalTime.of(20, 0)));
        OrgDatabase.addCreatedEvent(new Event(bigKidz, "Big K!dz Comedy Show", "A night of sketch comedy featuring Vassar's oldest sketch group", "Campus Theater", LocalDate.of(2025, 5, 11), LocalTime.of(21, 0)));
        OrgDatabase.addCreatedEvent(new Event(camerata, "Early Music Concert", "A performance by the Camerata early music ensemble", "Music Hall", LocalDate.of(2025, 5, 17), LocalTime.of(20, 0)));
        OrgDatabase.addCreatedEvent(new Event(ceramicsClub, "Pottery Workshop", "A hands-on pottery workshop to learn new techniques", "Ceramics Studio", LocalDate.of(2025, 5, 8), LocalTime.of(14, 0)));
        OrgDatabase.addCreatedEvent(new Event(chineseStudentCommunity, "Chinese New Year Celebration", "A celebration of the Lunar New Year with performances and food", "Campus Center", LocalDate.of(2025, 5, 21), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(new Event(choice, "Safer Sex Education Workshop", "A workshop providing information on safer sex practices", "Health Center", LocalDate.of(2025, 5, 10), LocalTime.of(15, 0)));
        OrgDatabase.addCreatedEvent(new Event(climbingTeam, "Climbing Gym Social", "A fun evening of climbing and socializing", "Vassar Climbing Gym", LocalDate.of(2025, 5, 12), LocalTime.of(19, 0)));
        OrgDatabase.addCreatedEvent(new Event(hype, "Intro to Hip-Hop Workshop", "Beginner-friendly hip-hop class led by HYPE dancers", "Main Gym", LocalDate.of(2025, 5, 13), LocalTime.of(17, 0)));
        OrgDatabase.addCreatedEvent(new Event(hype, "Hip-Hop on the Quad", "Outdoor dance performance showcasing student choreography", "Residential Quad", LocalDate.of(2025, 5, 15), LocalTime.of(16, 0)));
        OrgDatabase.addCreatedEvent(new Event(hype, "POC Dance Collaboration", "A collaboration between HYPE and ALANA orgs to celebrate hip-hop’s roots", "Villard Room", LocalDate.of(2025, 5, 17), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(new Event(portrait, "Portrait Writing Workshop", "Collaborative writing session exploring Asian American identity", "Library Collaboration Room", LocalDate.of(2025, 5, 12), LocalTime.of(16, 0)));
        OrgDatabase.addCreatedEvent(new Event(icedBrew, "Learn to Skate Night", "Free lessons and open skate for all skill levels", "Poughkeepsie Ice Arena", LocalDate.of(2025, 5, 12), LocalTime.of(20, 0)));
        OrgDatabase.addCreatedEvent(new Event(icedBrew, "Figure Skating Showcase", "Performance by students and local skaters", "Poughkeepsie Ice Arena", LocalDate.of(2025, 5, 16), LocalTime.of(18, 30)));
        OrgDatabase.addCreatedEvent(new Event(coalesceDanceEnsemble, "Dance Showcase", "A performance by the Coalesce Dance Ensemble", "Dance Theater", LocalDate.of(2025, 5, 16), LocalTime.of(20, 0)));
    }
}
