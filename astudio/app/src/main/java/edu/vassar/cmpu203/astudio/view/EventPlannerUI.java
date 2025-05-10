package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Interface for handling user actions from the EventPlannerFragment.
 * Implemented by the controller to respond to UI interactions.
 */
public interface EventPlannerUI {

    /**
     * Called when the user selects the option to create a new event.
     *
     * @param orgName The name of the organization creating the event.
     */
    void onCreateEventSelected(String orgName);

    /**
     * Called when the user chooses to return to the main welcome screen.
     */
    void onMainScreenSelected();

    /**
     * Called when the user selects an event to edit.
     *
     * @param event The event the user wants to edit.
     */
    void onEditEventSelected(Event event);
}
