public class Controller implements UI.Listener {

    private final UI ui;
    private final EventDatabase database;

    public Controller(UI ui, EventDatabase database) {
        this.ui = ui;
        this.database = database;
    }

    @Override
    public void studentRole() {
        ui.printStudentMenu();
    }

    @Override
    public void eventPlannerRole() {
        ui.printEventPlannerMenu();
    }

    @Override
    public void createEvent(String organization, String title, String location) {
        Event event = new Event(organization, title, location);
        database.addEvent(event);
        System.out.println("Event successfully created!");
    }

    @Override
    public void searchEventByOrganization(String organization) {
        System.out.println("Searching events for organization: " + organization);
        for (Event event : database.getEvents()) {
            if (event.getOrganization().equalsIgnoreCase(organization)) {
                System.out.println(event);
            }
        }
    }
}
