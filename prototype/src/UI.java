import java.util.List;
import java.util.Scanner;

public class UI {

    private Scanner scanner;
    private Listener listener;

    // Constructor that initializes the UI with a Scanner for user input
    public UI() {
        this.scanner = new Scanner(System.in);
    }
// The Controller will be notficied of user actions
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    // Interface that the Controller implements to handle user actions
    public interface Listener {
        void studentRole();
        void eventPlannerRole();
        void createEvent(String organization, String title, String location);
        void searchEventByOrganization(String organization);
    }


    // User selects role as student or event planner. Each slection will notify the listener (controller)
    public void printRoleSelection() {
        while (true) {
            System.out.println("Are you a Student or Event Planner?:");
            String roleChoice = scanner.nextLine();
            if (roleChoice.equalsIgnoreCase("student")) {
                listener.studentRole();
            } else if (roleChoice.equalsIgnoreCase("event planner")) {
                listener.eventPlannerRole();
            } else if (roleChoice.equalsIgnoreCase("exit")) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid input. Please choose 'student' or 'event planner'.");
            }
        }
    }
// Method for student role. It asks what organization the student wants to find
    public void printStudentMenu() {
        System.out.println("What organization are you searching for?");
        String organization = scanner.nextLine();
        listener.searchEventByOrganization(organization);
    }
// Method for event planner role. user creates new events based on their inputs
    public void printEventPlannerMenu() {
        System.out.println("Create a new event!");
        System.out.print("Organization: ");
        String organization = scanner.nextLine();
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Location: ");
        String location = scanner.nextLine();
        // sends event details to controller to make new event
        listener.createEvent(organization, title, location);
    }
 //  Student role. It prints a list of events that match the organization's name
    public void displayEventsByOrganization(EventDatabase database, String orgName) {
        System.out.println("Searching events for organization: " + orgName);
        List<Event> events = database.getEvents();
        boolean found = false;

        for (Event event : events) {
            if (event.getOrganization().equalsIgnoreCase(orgName)) {
                System.out.println(event);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No events found for organization: " + orgName);
        }
    }
}
