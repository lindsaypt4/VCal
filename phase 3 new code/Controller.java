import java.util.ArrayList;
import java.util.List;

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
        database.addEvent(event);  // Store event in the correct database
        ui.printEventCreationSuccess();  // Delegate print to UI
        System.out.println("Created event: " + event);  // Debugging line
    }

    @Override
    public void searchEventByOrganization(String organization) {
        List<Event> filteredEvents = database.searchEventsByOrganization(organization);
        if (filteredEvents.isEmpty()) {
            ui.printError("No events found for the organization: " + organization);
        } else {
            ui.displayEvents(filteredEvents);  // This will display events using the updated toString format
        }
    }

    @Override
    public void searchEventsByDate(String dateInput) {
        String[] inputParts = dateInput.split(" ");
        List<Event> filteredEvents = new ArrayList<>();

        if (inputParts.length == 1) {  // Month search
            filteredEvents = database.searchEventsByMonth(inputParts[0]);
            ui.displayEvents(filteredEvents);  // Display filtered events
        } else if (inputParts.length == 2) {  // Specific day search
            try {
                int day = Integer.parseInt(inputParts[1]);
                filteredEvents = database.searchEventsByDay(inputParts[0], day);
                ui.displayEvents(filteredEvents);  // Display filtered events
            } catch (NumberFormatException e) {
                ui.printError("Invalid day input. Please enter a valid day.");
            }
        } else {
            ui.printError("Invalid date input. Please enter a month or a specific day.");
        }
    }

}
