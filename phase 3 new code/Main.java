public class Main {
    public static void main(String[] args) {

        EventDatabase database = new EventDatabase();
        SampleDataBase sampleDataBase = new SampleDataBase();
        UI ui = new UI();

        Controller controller = new Controller(ui, database, sampleDataBase);
        ui.setListener(controller);

        // Start the role selection and loop until the user exits
        while (true) {
            // Display role selection screen
            ui.printRoleSelection();

        }
    }
}
