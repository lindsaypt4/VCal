package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;

public class Organization {

   private String organizationName;

   private ArrayList<Event> orgEvents;

    public Organization(String organizationName) {
        this.organizationName = organizationName;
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

    //getorgevents takes event and adds to the orgEVents. When click, the controller calls getorgEvents.

}
