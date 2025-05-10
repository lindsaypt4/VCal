package edu.vassar.cmpu203.astudio.view;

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

        /**
         * Called when the user chooses to delete the event.
         *
         * @param event The event to be deleted.
         */
        void onDeleteEvent(Event event);
    }
}
