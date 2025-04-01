public class Controller implements UI.Listener {

    private final UI ui;
    private final EventDatabase database;
    private final SampleDataBase sampleDataBase;

    public Controller(UI ui, EventDatabase database, SampleDataBase sampleDataBase) {
        this.ui = ui;
        this.database = database;
        this.sampleDataBase = sampleDataBase;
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
    public void createEvent(String organization, String title, String location, String date, String time) {
        Event event = new Event(organization, title, location, date, time);
        sampleDataBase.addEvent(event);
        System.out.println("Event successfully created!");
    }

    @Override
    public void searchEventByOrganization(String organization) {
        System.out.println("Searching events for organization: " + organization);
        for (Event event : sampleDataBase.getEvents()) {
            if (event.getOrganization().equalsIgnoreCase(organization)) {
                System.out.println(event);
            }
        }
    }
}
