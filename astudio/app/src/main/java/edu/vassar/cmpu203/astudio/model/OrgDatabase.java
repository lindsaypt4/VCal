package edu.vassar.cmpu203.astudio.model;

import java.util.ArrayList;

public class OrgDatabase {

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