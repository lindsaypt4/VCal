public class Event {
    private String organization;
    private String title;
    private String location;
    private String date;  // Format: "Month Day"
    private String time;

    public Event(String organization, String title, String location, String date, String time) {
        this.organization = organization;
        this.title = title;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    // Getters for Event properties
    public String getOrganization() {
        return organization;
    }

    public String getTitle() {
        return title;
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

    // toString method for displaying event details
    @Override
    public String toString() {
        return "Organization: " + organization + "\n" +
                "Event Title: " + title + "\n" +
                "Location: " + location + "\n" +
                "Date: " + date + "\n" +
                "Time: " + time + "\n" +
                "----------------------------";
    }

}
