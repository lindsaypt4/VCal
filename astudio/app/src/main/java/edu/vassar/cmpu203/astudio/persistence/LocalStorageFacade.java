package edu.vassar.cmpu203.astudio.persistence;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Handles saving, updating, deleting, and loading {@link Event} objects using local storage.
 */
public class LocalStorageFacade implements PersistenceFacade {

    /** Name of the file used to persist events. */
    private static final String EVENTS_FNAME = "events.astudio";

    private final File file;

    /**
     * Constructs a new LocalStorageFacade.
     *
     * @param context the Android context used to locate the file directory
     */
    public LocalStorageFacade(Context context) {
        this.file = new File(context.getFilesDir(), EVENTS_FNAME);
    }

    /**
     * Saves a new event to local storage
     *
     * @param event the event to save
     */
    @Override
    public void saveEvent(@NonNull Event event) {
        boolean append = this.file.exists();
        try (
                FileOutputStream fos = new FileOutputStream(this.file, true);
                ObjectOutputStream oos = append ? new AppendableObjectOutputStream(fos) : new ObjectOutputStream(fos)
        ) {
            oos.writeObject(event);
            loadEvents(new DataListener<List<Event>>() {
                @Override
                public void onDataReceived(@NonNull List<Event> data) {
                }

                @Override
                public void onNoDataFound() {
                }
            });
        } catch (IOException ignored) {}
    }

    /**
     * Deletes an event from local storage by rewriting the file
     *
     * @param event the event to delete
     */
    @Override
    public void deleteEvent(@NonNull Event event) {
        List<Event> updated = new ArrayList<>();
        boolean deleted = false;

        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event e = (Event) ois.readObject();
                        if (e.getId().equals(event.getId())) {
                            deleted = true;
                        } else {
                            updated.add(e);
                        }
                    } catch (EOFException eof) {
                        break;
                    } catch (ClassNotFoundException ignored) {}
                }
            } catch (IOException ignored) {}
        }

        if (deleted) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.file))) {
                for (Event e : updated) {
                    oos.writeObject(e);
                }
                loadEvents(new DataListener<List<Event>>() {
                    @Override
                    public void onDataReceived(@NonNull List<Event> data) {
                    }

                    @Override
                    public void onNoDataFound() {
                    }
                });
            } catch (IOException ignored) {}
        }
    }

    /**
     * Updates an existing event by replacing its entry in the local file.
     *
     * @param event the event with updated data
     */
    @Override
    public void updateEvent(@NonNull Event event) {
        List<Event> updatedEvents = new ArrayList<>();
        boolean eventUpdated = false;

        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event e = (Event) ois.readObject();
                        if (e.getId().equals(event.getId())) {
                            updatedEvents.add(event);
                            eventUpdated = true;
                        } else {
                            updatedEvents.add(e);
                        }
                    } catch (EOFException eof) {
                        break;
                    } catch (ClassNotFoundException ignored) {}
                }
            } catch (IOException ignored) {}
        }

        if (eventUpdated) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.file))) {
                for (Event e : updatedEvents) {
                    oos.writeObject(e);
                }
                loadEvents(new DataListener<List<Event>>() {
                    @Override
                    public void onDataReceived(@NonNull List<Event> data) {
                        // Optional: handle reloaded data
                    }

                    @Override
                    public void onNoDataFound() {
                        // Optional: handle no data found
                    }
                });
            } catch (IOException ignored) {}
        }
    }

    /**
     * Loads all events from local storage and delivers them to the provided listener.
     *
     * @param listener callback to receive the list of loaded events or a no-data notification
     */
    @Override
    public void loadEvents(@NonNull DataListener<List<Event>> listener) {
        List<Event> events = new ArrayList<>();

        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event event = (Event) ois.readObject();
                        events.add(event);
                    } catch (EOFException eof) {
                        break;
                    } catch (ClassNotFoundException ignored) {}
                }
            } catch (IOException ignored) {}
        }

        if (events.isEmpty()) {
            listener.onNoDataFound();
        } else {
            listener.onDataReceived(events);
        }
    }

    /**
     * A subclass of ObjectOutputStream that avoids writing a header when appending objects to a file.
     */
    private static class AppendableObjectOutputStream extends ObjectOutputStream {
        public AppendableObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }

        @Override
        protected void writeStreamHeader() throws IOException {
            reset(); // Avoid writing a new header
        }
    }
}
