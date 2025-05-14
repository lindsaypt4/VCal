package edu.vassar.cmpu203.astudio.persistence;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.astudio.model.Event;

/**
 * A Firestore-backed implementation of the PersistenceFacade interface.
 * Handles saving, updating, deleting, and loading Event objects from Firestore.
 */
public class FirestoreFacade implements PersistenceFacade {

    /** Name of the Firestore collection used to store events. */
    private static final String EVENTS_COLLECTION = "events";

    /** Reference to the Firestore events collection. */
    private final CollectionReference eventsCref = FirebaseFirestore.getInstance().collection(EVENTS_COLLECTION);

    /**
     * Saves a new event to Firestore. If the event already exists, it is overwritten.
     *
     * @param event the event to save
     */
    @Override
    public void saveEvent(@NonNull Event event) {
        this.eventsCref.document(event.getId())
                .set(event.toMap())
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.i("FirestoreFacade", "Event saved successfully.");
                        reloadEventsIfNeeded(true);
                    } else {
                        Log.e("FirestoreFacade", "Failed to save event", task.getException());
                    }
                });
    }

    /**
     * Updates an existing event in Firestore by merging new data with the existing document.
     *
     * @param event the event with updated details
     */
    @Override
    public void updateEvent(@NonNull Event event) {
        this.eventsCref.document(event.getId())
                .set(event.toMap(), SetOptions.merge())
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.i("FirestoreFacade", "Event updated successfully.");
                        reloadEventsIfNeeded(true);
                    } else {
                        Log.e("FirestoreFacade", "Failed to update event", task.getException());
                    }
                });
    }

    /**
     * Deletes an event from Firestore.
     *
     * @param event the event to delete
     */
    @Override
    public void deleteEvent(@NonNull final Event event) {
        this.eventsCref.document(event.getId())
                .delete()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.i("FirestoreFacade", "Event deleted successfully.");
                        reloadEventsIfNeeded(true);
                    } else {
                        Log.e("FirestoreFacade", "Failed to delete event", task.getException());
                    }
                });
    }

    /**
     * Loads all events from Firestore and notifies the provided listener with the results.
     *
     * @param listener callback to receive the list of loaded events or notification if none found
     */
    @Override
    public void loadEvents(@NonNull DataListener<List<Event>> listener) {
        this.eventsCref.get().addOnCompleteListener(task -> {
            if (task.isSuccessful() && task.getResult() != null) {
                List<Event> events = new ArrayList<>();
                for (DocumentSnapshot doc : task.getResult()) {
                    Event event = Event.fromMap(doc.getData(), doc.getId());
                    events.add(event);
                }
                listener.onDataReceived(events);
            } else {
                listener.onNoDataFound();
            }
        });
    }

    /**
     * Reloads events from Firestore if specified.
     *
     * @param shouldReload true to trigger a reload of all events
     */
    private void reloadEventsIfNeeded(boolean shouldReload) {
        if (shouldReload) {
            loadEvents(new DataListener<List<Event>>() {
                @Override
                public void onDataReceived(@NonNull List<Event> data) {
                    Log.i("FirestoreFacade", "Reloaded " + data.size() + " events.");
                }

                @Override
                public void onNoDataFound() {
                    Log.w("FirestoreFacade", "No events found after reload.");
                }
            });
        }
    }
}
