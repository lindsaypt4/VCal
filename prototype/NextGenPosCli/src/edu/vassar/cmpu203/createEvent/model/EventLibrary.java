package edu.vassar.cmpu203.nextgenpos.model;

import java.util.LinkedList;
import java.util.List;

/**
 * Represents an event
 */
public class Event {

    private final List<SalesLineItem> lineItems; // the line items the sale contains
    /**
     * Represents the different states a sale can be on.
     */
    /**
     * Empty constructor.
     */

    public Event() { this.event = new LinkedList<>(); }


    /**
     * Returns event details
     *
     * @return the event's details
     *
     */
    public Event getEventDetails() { return getEventDetails(); }

    /**
     * Sets the sale's state to the one passed in as an argument.
     *
     * @param state the state to set the sale to.
     */
    public void setState(final State state) { this.state = state; }

    /**
     * Creates line item and associates it with the sale.
     *
     * @param name the item's name
     * @param qty the number of units
     */
    public void addLineItem(final String name, final int qty) {
        final SalesLineItem sli = new SalesLineItem(name, qty);
        this.lineItems.add(sli);
    }

    /**
     * Returns a textual representation of the sale, comprised of the concatenation of the representation
     * of its line items.
     *
     * @return the sale's textual representation
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SalesLineItem sli : this.lineItems) {
            sb.append(sli.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
