package edu.vassar.cmpu203.astudio.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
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

    // Method that adds event that the user created to the array list
    public static void addUserCreatedEvent(Event event) {
        userCreatedEvents.add(event);
    }

    // Get all events that the user created
    public static List<Event> getUserCreatedEvents() {
        return new ArrayList<>(userCreatedEvents); // Return a copy of the list for safety
    }

    // Get all events including database and events the user created, sorted by date and time
    public static List<Event> getAllEvents() {
        Set<Event> events = new HashSet<>(userCreatedEvents); // Avoid duplicates
        for (Organization org : organizationMap.values()) {
            events.addAll(org.getEvents()); // Add org events
        }

        // Sort by date and time
        List<Event> eventList = new ArrayList<>(events);
        eventList.sort((e1, e2) -> {
            int dateCompare = e1.getDate().compareTo(e2.getDate());
            if (dateCompare != 0) return dateCompare;
            return e1.getTime().compareTo(e2.getTime());
        });

        return eventList;
    }

    // Getter method for an organization
    public static Organization getOrganization(String orgName) {
        Organization org = organizationMap.get(orgName);
        if (org == null) {
            logger.warning("Organization not found: " + orgName);
        }
        return org;
    }

    // Add organizations to map
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    // Getter method for all organizations
    public static List<Organization> getAllOrganizations() {
        return Collections.unmodifiableList(new ArrayList<>(organizationMap.values())); // Return unmodifiable list for safety
    }

    // Method to get events by organization name
    public static List<Event> getEventsByOrganization(String organizationName) {
        List<Event> events = new ArrayList<>();
        for (Organization org : organizationMap.values()) {
            if (org.getName().toLowerCase().contains(organizationName.toLowerCase())) {
                events.addAll(org.getEvents());
            }
        }
        return events;
    }

    // Sample database with organizations and events to display in recycler view
    public static void loadSampleOrganizations() {
        if (!organizationMap.isEmpty()) return; // Skip if organizations already loaded

        Organization vcPlusPlus = new Organization("VC++");
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Hackathon", "Join us for 24 hours of coding!", "Library",
                LocalDate.of(2025, 4, 18), LocalTime.of(18, 0))); // 6 PM
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Coding Workshop", "Intro to Android", "Rocky 200",
                LocalDate.of(2025, 4, 20), LocalTime.of(17, 0))); // 5 PM

        Organization asa = new Organization("ASA");
        asa.addEvent(new Event(asa, "Culture Night", "Celebrate with food & performances", "College Center",
                LocalDate.of(2025, 4, 21), LocalTime.of(19, 0))); // 7 PM

        Organization greens = new Organization("Vassar Greens");
        greens.addEvent(new Event(greens, "Compost Workshop", "Learn to compost your waste", "Ferguson Lawn",
                LocalDate.of(2025, 4, 22), LocalTime.of(14, 0))); // 2 PM

        Organization vice = new Organization("ViCE");
        vice.addEvent(new Event(vice, "Spring Concert", "Live music on Noyes Circle", "Noyes Circle",
                LocalDate.of(2025, 4, 23), LocalTime.of(20, 0))); // 8 PM

        Organization hype = new Organization("HYPE");
        hype.addEvent(new Event(hype, "Showcase", "Don’t miss our semester performance", "Kenyon Hall",
                LocalDate.of(2025, 4, 25), LocalTime.of(21, 0))); // 9 PM

        // Add all organizations to the map
        addOrganization(vcPlusPlus);
        addOrganization(asa);
        addOrganization(greens);
        addOrganization(vice);
        addOrganization(hype);
    }
}
