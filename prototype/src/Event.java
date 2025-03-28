
class Event {
    private String organization;
    private String eventTitle;
    private String location;

    public Event(String organization, String eventTitle, String location) {
        this.organization = organization;
        this.eventTitle = eventTitle;
        this.location = location;
    }

    public String getOrganization() {
        return organization;
    }

    @Override
    public String toString() {
        return "Organization: " + organization + "\n" +
                "Event Title: " + eventTitle + "\n" +
                "Location: " + location + "\n" +
                "----------------------------";
    }
}