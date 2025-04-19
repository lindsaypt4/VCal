package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new HashMap<>();
    private static final ArrayList<Event> userCreatedEvents = new ArrayList<>();

  // Method that adds event that the user craeted to the array list
    public static void addUserCreatedEvent(Event event) {
        userCreatedEvents.add(event);
    }

    // Get all events that the user created
    public static ArrayList<Event> getUserCreatedEvents() {
        return new ArrayList<>(userCreatedEvents);
    }

    // Get all events including database and events the user created
    public static ArrayList<Event> getAllEvents() {
        ArrayList<Event> events = new ArrayList<>(userCreatedEvents); // Start with user-created
        for (Organization org : organizationMap.values()) {
            events.addAll(org.getEvents()); // Add org events
        }
        return events;
    }

    // Getter method for an organization
    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    // Add organizaions to map
    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }
    // Getter method for all organizaions
    public static List<Organization> getAllOrganizations() {
        return new ArrayList<>(organizationMap.values());
    }

    // Sample database with organizations and events to display in recycler view
    public static void loadSampleOrganizations() {
        if (!organizationMap.isEmpty()) return;

        Organization vcPlusPlus = new Organization("VC++");
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Hackathon", "Library", "Join us for 24 hours of coding!", "April 18", "6 PM"));
        vcPlusPlus.addEvent(new Event(vcPlusPlus, "Coding Workshop", "Intro to Android", "Rocky 200", "April 20", "5 PM"));

        Organization asa = new Organization("ASA");
        asa.addEvent(new Event(asa, "Culture Night", "Celebrate with food & performances", "College Center", "April 21", "7 PM"));

        Organization greens = new Organization("Vassar Greens");
        greens.addEvent(new Event(greens, "Compost Workshop", "Learn to compost your waste", "Ferguson Lawn", "April 22", "2 PM"));

        Organization vice = new Organization("ViCE");
        vice.addEvent(new Event(vice, "Spring Concert", "Live music on Noyes Circle", "Noyes Circle", "April 23", "8 PM"));

        Organization hype = new Organization("HYPE");
        hype.addEvent(new Event(hype, "Showcase", "Don’t miss our semester performance", "Kenyon Hall", "April 25", "9 PM"));

        addOrganization(vcPlusPlus);
        addOrganization(asa);
        addOrganization(greens);
        addOrganization(vice);
        addOrganization(hype);
    }
}
