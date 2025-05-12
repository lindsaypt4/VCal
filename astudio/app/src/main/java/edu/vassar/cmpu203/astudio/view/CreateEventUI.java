package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * A listener interface for handling user actions (add details, submit, or cancel event) from the CreateEventFragment
 */
public interface CreateEventUI {

    /**
     * Listener interface for receiving callbacks from the CreateEvent UI.
     */
    interface Listener {

        /**
         * Called when the user inputs the event details for creating an event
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
