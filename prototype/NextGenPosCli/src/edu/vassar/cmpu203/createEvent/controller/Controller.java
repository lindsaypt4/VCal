package edu.vassar.cmpu203.nextgenpos.controller;

import edu.vassar.cmpu203.nextgenpos.model.Sale;
import edu.vassar.cmpu203.nextgenpos.view.CmdLineUI;
import edu.vassar.cmpu203.nextgenpos.view.UI;

import java.util.LinkedList;
import java.util.List;

/**
 * Implements the UI listener interface. Entry point into the application.
 */
public class Controller implements UI.Listener {

    private final UI ui;
    private Sale curSale; // reference to current sale
    private final List<Sale> doneSales = new LinkedList<>(); // stores completed sales

    /**
     * Bootstraps the program.
     *
     * @param args command line arguments (ignored)
     */
    public static void main(String[] args){

        // create ui and controller
        final UI ui = new CmdLineUI();
        final Controller controller = new Controller(ui);

        ui.setListener(controller); // connect ui to controller
        ui.runMainMenu(); // run top-level ui
    }

    /**
     * Constructor method.
     *
     * @param ui the user interface to use.
     */
    private Controller(final UI ui) { this.ui = ui; }

    /**
     * Called when a new sale is to be started.
     */
    @Override
    public void onNewSale() {
        this.curSale = new Sale();
        this.curSale.setState(Sale.State.ADDING_ITEMS);
        this.ui.runAddItems();
    }

    /**
     * Called when an item is to be added onto the sale.
     *
     * @param name name of product to add
     * @param qty number of units to add
     */
    @Override
    public void onAddItem(final String name, final int qty) {
        this.curSale.addLineItem(name, qty);
        this.ui.updateSaleDisplay(this.curSale);
    }

    /**
     * Called when the user has finished adding items to a sale.
     */
    @Override
    public void onDoneAddingItems() {

        // are we in the expected state?
        if (this.curSale.getState() != Sale.State.ADDING_ITEMS) { return; }

        this.curSale.setState(Sale.State.UNPAID); // sale now unpaid
        this.doneSales.add(this.curSale);
    }
}
