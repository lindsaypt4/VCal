package edu.vassar.cmpu203.nextgenpos.model;

/**
 * Represents a line item that is part of a sale.
 *
 * @param name: the line item's name
 * @param qty: the line item's quantity
 */
public record SalesLineItem(String name, int qty) {

    /**
     * Returns a textual representation of the line item.
     *
     * @return the item's textual representation
     */
    @Override
    public String toString() {
        return String.format("%d units of %s", this.qty, this.name);
    }

}
