package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Interface representing the UI component for editing or deleting an event.
 * Includes a nested listener interface to handle user interactions with the EditEventFragment.
 */
public interface EditEventUI {

    /**
     * Listener interface for responding to user actions related to event editing.
     */
    interface Listener {
<<<<<<< HEAD
        void onUpdateEventDetails(Event event, String title, String description, String location, LocalDate date, LocalTime time);

        void onSubmitEditEvent();

        void onCancelEditEvent();
=======

        /**
         * Called when the user confirms editing an event.
         *
         * @param originalEvent The original event before changes.
         * @param updatedEvent  The updated event after editing.
         */
        void onConfirmEdit(Event originalEvent, Event updatedEvent);

        /**
         * Called when the user cancels the event editing process.
         */
        void onCancelEdit();
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3

        /**
         * Called when the user chooses to delete the event.
         *
         * @param event The event to be deleted.
         */
        void onDeleteEvent(Event event);
    }
}
