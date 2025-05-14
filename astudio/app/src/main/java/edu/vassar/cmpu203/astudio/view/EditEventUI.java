package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Interface representing the UI contract for editing an event.
 */
public interface EditEventUI {

    /**
     * Listener interface for handling user interactions within the EditEventFragment.
     */
    interface Listener {

        /**
         * Called when the user updates the event details.
         *
         * @param event       The original event being edited.
         * @param title       The updated event title.
         * @param description The updated event description.
         * @param location    The updated event location.
         * @param date        The updated event date.
         * @param time        The updated event time.
         */
        void onUpdateEventDetails(Event event, String title, String description,
                                  String location, LocalDate date, LocalTime time);

        /**
         * Called when the user submits the edited event.
         */
        void onSubmitEditEvent();

        /**
         * Called when the user cancels the edit process.
         */
        void onCancelEditEvent();

        /**
         * Called when the user chooses to delete the event.
         *
         * @param event The event to be deleted.
         */
        void onDeleteEvent(Event event);
    }
}
