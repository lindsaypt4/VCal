package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Interface for handling user interactions from the EventPlannerFragment.
 */

public interface EventPlannerUI {

    /**
     * Implemented when user selects the option to create a new event.
     *
     * @param orgName The name of the organization creating the event.
     * @param orgPin  A unique identifier (e.g., pin) associated with the organization.
     */
    void onCreateEventSelected(String orgName, int orgPin);

    /**
     * Implemented when the user chooses to return to the WelcomeFragment.
     */
    void onReturnToWelcomeFragment();

    /**
     * Implemented when the user clicks on an event to edit.
     *
     * @param event The event selected by the user for editing.
     */
    void onEditEventSelected(Event event);
}
