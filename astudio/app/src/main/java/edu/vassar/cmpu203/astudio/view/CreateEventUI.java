package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Interface representing the UI component responsible for creating a new event.
 * It defines a nested listener interface for handling user actions from the event creation screen.
 */
public interface CreateEventUI {

    /**
     * Listener interface for receiving callbacks from the CreateEvent UI.
     */
    interface Listener {

        /**
         * Called when the user submits the event creation form with all required details.
         *
         * @param orgName     The name of the organization creating the event.
         * @param orgPin      The PIN associated with the organization.
         * @param eventTitle  The title of the event.
         * @param description A description of the event.
         * @param location    The location of the event.
         * @param date        The date of the event.
         * @param time        The time the event will occur.
         */
        void onAddDetails(String orgName, int orgPin, String eventTitle, String description, String location, LocalDate date, LocalTime time);

        /**
         * Called when the user cancels the event creation process.
         */
        void onCancelCreateEvent();

        /**
         * Called after a valid event submission is made.
         */
        void onSubmitCreateEvent();
    }
}
