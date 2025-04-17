package edu.vassar.cmpu203.astudio.model;


import java.util.ArrayList;


public class Organization {


    private String organizationName;
    private ArrayList<Event> orgEvents;


    public Organization(String organizationName) {
        this.organizationName = organizationName;
        this.orgEvents = new ArrayList<>();  // Initialize the event list
    }


    public String getOrganizationName() {
        return organizationName;
    }


    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }


    public ArrayList<Event> getOrgEvents() {
        return orgEvents;
    }


    public void addEvent(Event event) {
        this.orgEvents.add(event);  // Add an event to the organization's event list
    }
}

