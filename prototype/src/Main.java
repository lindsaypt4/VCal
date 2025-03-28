public class Main {

    public static void main(String[] args) {
        // Create the database and UI objects
        EventDatabase database = new EventDatabase();
        UI ui = new UI();

        // Create the Controller with ui and database inputs
        Controller controller = new Controller(ui, database, new SampleDataBase());
        ui.setListener(controller); // Connect UI to controller

        // Start the role selection. This will loop everytime the student and event planner tasks are complete
        ui.printRoleSelection(); // Prints 'Student or Event Planner'
    }
}
