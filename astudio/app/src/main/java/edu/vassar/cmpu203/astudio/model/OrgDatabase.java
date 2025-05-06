package edu.vassar.cmpu203.astudio.model;

import android.content.Context;
import android.util.Log;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();
    private static final List<Event> createdEvents = Collections.synchronizedList(new ArrayList<>());
    private static final List<Organization> subscribedOrgs = new ArrayList<>();

    public static void addCreatedEvent(Event event) {
        createdEvents.add(event);
    }

    public static List<Event> getCreatedEvents() {
        return new ArrayList<>(createdEvents);
    }

    public static List<Event> getSubscribedEvents() {
        Set<Event> events = new HashSet<>();
        for (Organization org : subscribedOrgs) {
            events.addAll(org.getEvents());
        }

        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));

        return eventList;
    }


    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    public static List<Organization> getAllOrganizations() {
        List<Organization> orgList = new ArrayList<>(organizationMap.values());
        orgList.sort(Comparator.comparing(Organization::getName)); // Sort alphabetically by name
        return Collections.unmodifiableList(orgList);
    }

    // Updated method to prevent duplicates in subscribedOrgs
    public static void addSubscribedOrg(Organization org) {
        if (org != null && !subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    public static void removeSubscribedOrg(Organization org) {
        subscribedOrgs.remove(org);
    }

    public static List<Organization> getSubscribedOrgs() {
        return new ArrayList<>(subscribedOrgs);
    }

    public static void loadDatabase(Context context) {
        // Clear the existing organizations to avoid duplicates
        organizationMap.clear();

        try {
            // Import the organizations and events from the CSV file
            OrgCSVImporter.importFromCSV(context);
            Log.d("OrgDatabase", "Database loaded successfully.");
        } catch (Exception e) {
            Log.e("OrgDatabase", "Failed to load database", e);
        }
    }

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

    // New method to get all events (both created and subscribed)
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
