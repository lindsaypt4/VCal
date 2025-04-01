
class Event {
    private String organization;
    private String eventTitle;
    private String location;
    private String date;
    private String time;

    public Event(String organization, String eventTitle, String location, String date, String time) {
        this.organization = organization;
        this.eventTitle = eventTitle;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    public String getOrganization() {
        return organization;
    }

    @Override
    public String toString() {
        return "Organization: " + organization + "\n" +
                "Event Title: " + eventTitle + "\n" +
                "Location: " + location + "\n" +
                "Date: " + date + "\n" +
                "Time: " + time + "\n" +
                "----------------------------";
    }
}