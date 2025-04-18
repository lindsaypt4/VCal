package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database for managing student organizations and their events.
 */
public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new HashMap<>();

    /**
     * Adds an event to the specified organization.
     * If the organization does not exist, it is created.
     */
    public static void addEventToOrganization(String orgName, Event event) {
        // Fetch or create the organization
        Organization org = organizationMap.getOrDefault(orgName, new Organization(orgName));

        // Add the event to the organization
        org.addEvent(event);

        // Store or update the organization in the map
        organizationMap.put(orgName, org);
    }

    /**
     * Returns a list of all events across all organizations.
     */
    public static ArrayList<Event> getAllEvents() {
        ArrayList<Event> events = new ArrayList<>();
        for (Organization org : organizationMap.values()) {
            events.addAll(org.getEvents());
        }
        return events;
    }

    /**
     * Returns the organization with the given name, or null if not found.
     */
    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    /**
     * Adds a new organization to the database.
     */
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    /**
     * Returns all organizations currently in the map.
     * For RecyclerView display.
     */
    public static List<Organization> getAllOrganizations() {
        return new ArrayList<>(organizationMap.values());
    }

    /**
     * Sample of orgs and events
     */
    public static void loadSampleOrganizations() {
        if (!organizationMap.isEmpty()) return; // prevent duplicate loading

        Organization vcPlusPlus = new Organization("VC++");
        vcPlusPlus.addEvent(new Event(
                vcPlusPlus, "Hackathon",
                "Library",
                "Join us for 24 hours of coding!",
                "April 18",
                "6 PM"
        ));
        vcPlusPlus.addEvent(new Event(
                vcPlusPlus, "Coding Workshop",
                "Intro to Android",
                "Rocky 200",
                "April 20",
                "5 PM"
        ));

        Organization asa = new Organization("ASA");
        asa.addEvent(new Event(
                asa, "Culture Night",
                "Celebrate with food & performances",
                "College Center",
                "April 21",
                "7 PM"
        ));

        Organization greens = new Organization("Vassar Greens");
        greens.addEvent(new Event(
                greens, "Compost Workshop",
                "Learn to compost your waste",
                "Ferguson Lawn",
                "April 22",
                "2 PM"
        ));

        Organization vice = new Organization("ViCE");
        vice.addEvent(new Event(
                vice, "Spring Concert",
                "Live music on Noyes Circle",
                "Noyes Circle",
                "April 23",
                "8 PM"
        ));

        Organization hype = new Organization("HYPE");
        hype.addEvent(new Event(
                hype, "Showcase",
                "Don’t miss our semester performance",
                "Kenyon Hall",
                "April 25",
                "9 PM"
        ));

        // Add organizations to the database
        addOrganization(vcPlusPlus);
        addOrganization(asa);
        addOrganization(greens);
        addOrganization(vice);
        addOrganization(hype);
    }
}
