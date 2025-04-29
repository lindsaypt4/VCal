package edu.vassar.cmpu203.astudio.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.logging.Logger;

public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();
    private static final List<Event> userCreatedEvents = Collections.synchronizedList(new ArrayList<>());
    private static final Logger logger = Logger.getLogger(OrgDatabase.class.getName());

    private static final List<Organization> subscribedOrgs = new ArrayList<>();

    // Add an event created by the user
    public static void addUserCreatedEvent(Event event) {
        userCreatedEvents.add(event);
    }

    // Get all events created by the user
    public static List<Event> getUserCreatedEvents() {
        return new ArrayList<>(userCreatedEvents);
    }

    // Get all events from all organizations
    public static List<Event> getAllEvents() {
        Set<Event> events = new HashSet<>(userCreatedEvents);
        for (Organization org : organizationMap.values()) {
            events.addAll(org.getEvents());
        }

        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));

        return eventList;
    }

    // Get all events from subscribed organizations
    public static List<Event> getSubscribedEvents() {
        Set<Event> events = new HashSet<>();
        for (Organization org : subscribedOrgs) {
            events.addAll(org.getEvents());
        }

        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));

        return eventList;
    }

    // Get a specific organization by name
    public static Organization getOrganization(String orgName) {
        Organization org = organizationMap.get(orgName);
        if (org == null) {
            logger.warning("Organization not found: " + orgName);
        }
        return org;
    }

    // Add a new organization to the database
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    // Returns all organizations from the map
    public static List<Organization> getAllOrganizations() {
        return Collections.unmodifiableList(new ArrayList<>(organizationMap.values()));
    }

    // Add an organization to the list of subscribed organizations
    public static void addSubscribedOrg(Organization org) {
        if (!subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    // Remove an organization from the subscribed list
    public static void removeSubscribedOrg(Organization org) {
        subscribedOrgs.remove(org);
    }

    // Get all subscribed organizations
    public static List<Organization> getSubscribedOrgs() {
        return new ArrayList<>(subscribedOrgs); // Return a copy of the subscribed organizations list
    }

    // Load sample organizations and their events into the database
    public static void loadSampleOrganizations() {
        if (!organizationMap.isEmpty()) return;

        // Create sample organizations and their events
        Organization vcPlusPlus = new Organization("VC++");
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Hackathon", "Join us for 24 hours of coding!", "Library",
                LocalDate.of(2025, 4, 18), LocalTime.of(18, 0)));
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Coding Workshop", "Intro to Android", "Rocky 200",
                LocalDate.of(2025, 4, 20), LocalTime.of(17, 0)));

        Organization asa = new Organization("ASA");
        asa.addEvent(new Event(asa, "Culture Night", "Celebrate with food & performances", "College Center",
                LocalDate.of(2025, 4, 21), LocalTime.of(19, 0)));

        Organization greens = new Organization("Vassar Greens");
        greens.addEvent(new Event(greens, "Compost Workshop", "Learn to compost your waste", "Ferguson Lawn",
                LocalDate.of(2025, 4, 22), LocalTime.of(14, 0)));

        Organization vice = new Organization("ViCE");
        vice.addEvent(new Event(vice, "Spring Concert", "Live music on Noyes Circle", "Noyes Circle",
                LocalDate.of(2025, 4, 23), LocalTime.of(20, 0)));

        Organization hype = new Organization("HYPE");
        hype.addEvent(new Event(hype, "Showcase", "Don’t miss our semester performance", "Kenyon Hall",
                LocalDate.of(2025, 4, 25), LocalTime.of(21, 0)));

        // Add organizations to the database
        addOrganization(vcPlusPlus);
        addOrganization(asa);
        addOrganization(greens);
        addOrganization(vice);
        addOrganization(hype);

        // After loading, initialize descriptions
        initializeOrganizationDescriptions();
    }

    // Initialize descriptions for known organizations
    private static void initializeOrganizationDescriptions() {
        setOrganizationDescription("VC++", "A vibrant community for C++ enthusiasts and developers.");
        setOrganizationDescription("ASA", "The Student Association that connects arts, culture, and academics.");
        setOrganizationDescription("Vassar Greens", "An eco-friendly group dedicated to sustainability and green practices.");
        setOrganizationDescription("ViCE", "A leadership organization empowering students through innovative events.");
        setOrganizationDescription("HYPE", "A dynamic performance group showcasing music, dance, and theater arts.");
    }

    // Helper method: Safely set description if organization exists
    private static void setOrganizationDescription(String orgName, String description) {
        Organization org = organizationMap.get(orgName);
        if (org != null) {
            org.setOrgDescription(description);
        } else {
            logger.warning("Organization not found: " + orgName);
        }
    }
}
