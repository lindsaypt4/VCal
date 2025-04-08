import java.util.List;
import java.util.Scanner;

public class UI {
    private Listener listener;

    public interface Listener {
        void studentRole();
        void eventPlannerRole();
        void createEvent(String organization, String title, String location, String date, String time);
        void searchEventByOrganization(String organization);
        void searchEventsByDate(String dateInput);
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public void printRoleSelection() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Please select your role:");
            System.out.println("1. Student");
            System.out.println("2. Event Planner");

            // Continuously prompt until valid input is received
            String input = scanner.nextLine();
            if ("1".equals(input)) {
                listener.studentRole();
                break;
            } else if ("2".equals(input)) {
                listener.eventPlannerRole();
                break;
            } else {
                System.out.println("Invalid choice. Please select 1 for Student or 2 for Event Planner.");
            }
        }
    }

    // Methods for Student Menu and Event Planner Menu
    public void printStudentMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Student Menu...");
            System.out.println("1. Search Event by Organization");
            System.out.println("2. Search Events by Date");
            System.out.println("3. Exit to Role Selection");

            String input = scanner.nextLine();
            if ("1".equals(input)) {
                System.out.println("Enter organization:");
                String organization = scanner.nextLine();
                listener.searchEventByOrganization(organization);
            } else if ("2".equals(input)) {
                System.out.println("Enter date (month day):");
                String dateInput = scanner.nextLine();
                listener.searchEventsByDate(dateInput);
            } else if ("3".equals(input)) {
                System.out.println("Exiting to Role Selection...");
                break;
            } else {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    public void printEventPlannerMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Event Planner Menu...");
            System.out.println("1. Create Event");
            System.out.println("2. Exit to Role Selection");

            String input = scanner.nextLine();
            if ("1".equals(input)) {
                System.out.println("Enter organization:");
                String organization = scanner.nextLine();
                System.out.println("Enter title:");
                String title = scanner.nextLine();
                System.out.println("Enter location:");
                String location = scanner.nextLine();
                System.out.println("Enter date (month day):");
                String date = scanner.nextLine();
                System.out.println("Enter time:");
                String time = scanner.nextLine();
                listener.createEvent(organization, title, location, date, time);
            } else if ("2".equals(input)) {
                System.out.println("Exiting to Role Selection...");
                break;
            } else {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    // Methods for Event Creation and Search Results
    public void printEventCreationSuccess() {
        System.out.println("Event successfully created!");
    }

    public void displayEvents(List<Event> events) {
        System.out.println("Displaying events:");
        for (Event event : events) {
            System.out.println(event);  // This automatically uses the toString method of the Event class
        }
    }



    public void printError(String errorMessage) {
        System.out.println("Error: " + errorMessage);
    }

    public void displayFilteredEvents(List<Event> events, String filterType) {
        System.out.println("Displaying filtered events by " + filterType + ":");
        for (Event event : events) {
            System.out.println("Event organization: " + event.getOrganization() + ", date: " + event.getDate());
        }
    }
}
