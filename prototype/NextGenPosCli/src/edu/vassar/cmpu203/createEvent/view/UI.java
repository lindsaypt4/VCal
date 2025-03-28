package edu.vassar.cmpu203.nextgenpos.view;

import edu.vassar.cmpu203.nextgenpos.model.Sale;

/**
 * Interface that defines the methods that the program's user interface should contain.
 */
public interface UI {

    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {

        /**
         * Called when a new sale is to be started.
         */
        void onNewSale();

        /**
         * Called when an item is to be added onto the sale.
         *
         * @param name name of product to add
         * @param qty number of units to add
         */
        void onAddItem(final String name, final int qty);

        /**
         * Called when the user has finished adding items to a sale.
         */
        void onDoneAddingItems();
    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object
     */
    void setListener(final Listener listener);

    /**
     * Runs the main menu user interface.
     */
    void runMainMenu();

    /**
     * Runs the add items user interface.
     */
    void runAddItems();

    /**
     * Updates display to reflect contents of the sale passed as an argument.
     *
     * @param sale the sale to be displayed
     */
    void updateSaleDisplay(final Sale sale);
}


