package edu.vassar.cmpu203.astudio.persistence;

import androidx.annotation.NonNull;
import java.util.List;
import edu.vassar.cmpu203.astudio.model.Event;

/**
 * A facade interface for abstracting different persistence mechanisms
 * Provides methods for saving, updating, deleting, and loading Event objects.
 */
public interface PersistenceFacade {

    /**
     * A generic listener interface used to handle data operations.
     *
     * @param <T> the type of data being returned
     */
    interface DataListener<T> {
        /**
         * Called when data is successfully received.
         *
         * @param data the received data
         */
        void onDataReceived(@NonNull T data);

        /**
         * Called when no data is found or available.
         */
        void onNoDataFound();
    }

    /**
     * Saves a new event to the storage system.
     *
     * @param event the event to save
     */
    void saveEvent(@NonNull Event event);

    /**
     * Updates an existing event in the storage system.
     *
     * @param event the event containing updated data
     */
    void updateEvent(@NonNull Event event);

    /**
     * Deletes an event from the storage system.
     *
     * @param event the event to delete
     */
    void deleteEvent(@NonNull Event event);

    /**
     * Loads all stored events and returns them a via the provided listener.
     *
     * @param listener the callback to handle the loaded events or a no-data condition
     */
    void loadEvents(@NonNull DataListener<List<Event>> listener);
}
