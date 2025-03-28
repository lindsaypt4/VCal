package edu.vassar.cmpu203.nextgenpos.view;

import edu.vassar.cmpu203.nextgenpos.model.Sale;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

/**
 * Class that provides a command-line based implementation of the UI interface.
 */
public class CmdLineUI implements UI {

    private final Scanner iscanner = new Scanner(System.in);
    private final PrintStream ostream = System.out;
    private Listener listener; // the controller listening in to UI-generated events

    /**
     * Empty constructor.
     */
    public CmdLineUI() { }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object
     */
    @Override
    public void setListener(Listener listener) { this.listener = listener; }

    /**
     * Runs the main menu user interface.
     */
    @Override
    public void runMainMenu() {
        this.ostream.println("Welcome to Next Gen POS");

        boolean running = true;
        while (running) {
            this.ostream.print("Main menu options: new sale, exit: ");
            final String cmd = this.readInputString();

            switch (cmd) {
                case "new sale":
                    if (this.listener != null) this.listener.onNewSale();
                    break;
                case "exit":
                    running = false;
                    break;
                default:
                    this.ostream.println("Invalid command. Please try again.");
            }
        }
        this.ostream.println("Goodbye! 👋");
    }

    /**
     * Runs the add items user interface.
     */
    @Override
    public void runAddItems() {

        this.ostream.println("~~~ new sale ~~~");

        while (true) {
            this.ostream.println("~~~ new item ~~~");
            this.ostream.print("Name (enter for done): ");
            final String itemName = this.readInputString();

            if (itemName.isEmpty()) {
                if (this.listener != null) this.listener.onDoneAddingItems();
                break;
            }

            this.ostream.print("Quantity: ");
            final int itemQty = this.readPosInteger();

            if (this.listener != null) this.listener.onAddItem(itemName, itemQty);
        }
        this.ostream.println("Sale complete.");
    }

    /**
     * Updates display to reflect contents of the sale passed as an argument.
     *
     * @param sale the sale to be displayed
     */
    @Override
    public void updateSaleDisplay(final Sale sale) {
        this.ostream.println("~~~ current items ~~~");
        this.ostream.print(sale.toString());
    }

    /**
     * Reads a string from the user.
     *
     * @return the string read
     */
    private String readInputString() { return this.iscanner.nextLine().toLowerCase(Locale.ROOT); }

    /**
     * Reads a positive integer from the user.
     *
     * @return the positive integer read
     */
    private int readPosInteger() {
        int retval = 0;
        while (retval <= 0) {
            try {
                retval = Integer.parseInt(this.iscanner.nextLine());
            } catch (NumberFormatException _) { }

            if (retval <= 0) this.ostream.println("Need positive integer. Please try again.");
        }
        return retval;
    }
}
