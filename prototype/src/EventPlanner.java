public class EventPlanner {

    private UI ui;
    private EventDatabase database;

    public EventPlanner(UI ui, EventDatabase database) {
        this.ui = ui;
        this.database = database;
    }

    // Method called by the Controller to create a new event
    public void createNewEvent(String organization, String title, String location) {
        Event newEvent = new Event(organization, title, location);
        database.addEvent(newEvent);
        System.out.println("Event successfully added!");
    }
}
