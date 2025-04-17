package edu.vassar.cmpu203.astudio.model;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class OrgDatabase {


    private static final Map<String, Organization> organizationMap = new HashMap<>();


    // Adds event to an organization
    public static void addEventToOrganization(String orgName, Event event) {
        Organization org = organizationMap.getOrDefault(orgName, new Organization(orgName));
        org.addEvent(event);
        organizationMap.put(orgName, org);
    }


    // Example of an Organization class that stores events
    static class Organization {
        private String name;
        private Map<String, Event> events = new HashMap<>();


        public Organization(String name) {
            this.name = name;
        }


        public void addEvent(Event event) {
            events.put(event.getTitle(), event);  // Adding event by its title as a key
        }
    }

    public static ArrayList<Organization> getSampleOrganizations() {
        ArrayList<Organization> orgs = new ArrayList<>();

        orgs.add(new Organization("VC++"));
        orgs.add(new Organization("ASA"));
        orgs.add(new Organization("Vassar Greens"));
        orgs.add(new Organization("ViCE Music"));
        orgs.add(new Organization("Burlesque"));

        return orgs;
    }
}

