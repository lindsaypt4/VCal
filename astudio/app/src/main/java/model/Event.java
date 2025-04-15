package model;
public class Event {
    private Organization organization;
    private String eventTitle;
    private String location;
    private String date;
    private String time;

    public Event(String eventTitle, String location, String date, String time) {
        this.eventTitle = eventTitle;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
        organization.getOrgEvents().add(this);
    }

    public Organization getOrganization() {
        return organization;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}