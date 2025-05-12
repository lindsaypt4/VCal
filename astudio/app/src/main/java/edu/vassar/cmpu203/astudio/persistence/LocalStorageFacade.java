package edu.vassar.cmpu203.astudio.persistence;

import android.content.Context;

import androidx.annotation.NonNull;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.astudio.model.Event;

public class LocalStorageFacade implements PersistenceFacade {

    private static final String EVENTS_FNAME = "events.astudio";
    private final File file;

    public LocalStorageFacade(Context context) {
        this.file = new File(context.getFilesDir(), EVENTS_FNAME);
    }

    @Override
    public void saveEvent(@NonNull Event event) {
        boolean append = this.file.exists();
        try (
                FileOutputStream fos = new FileOutputStream(this.file, true);
                ObjectOutputStream oos = append ? new AppendableObjectOutputStream(fos) : new ObjectOutputStream(fos)
        ) {
            oos.writeObject(event);
        } catch (IOException ignored) {}
    }

    @Override
    public void loadAllEvents(@NonNull DataListener<List<Event>> listener) {
        List<Event> events = new ArrayList<>();
        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event e = (Event) ois.readObject();
                        events.add(e);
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

    @Override
    public void getEventByTitleDateTime(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull DataListener<Event> listener) {
        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event e = (Event) ois.readObject();
                        if (e.getTitle().equals(title) && e.getDate().toString().equals(date) && e.getTime().toString().equals(time)) {
                            listener.onDataReceived(e);
                            return;
                        }
                    } catch (EOFException eof) {
                        break;
                    } catch (ClassNotFoundException ignored) {}
                }
            } catch (IOException ignored) {}
        }

        listener.onNoDataFound();
    }

    @Override
    public void deleteEvent(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull BinaryResultListener listener) {
        List<Event> updated = new ArrayList<>();
        boolean deleted = false;

        if (this.file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.file))) {
                while (true) {
                    try {
                        Event e = (Event) ois.readObject();
                        if (e.getTitle().equals(title) && e.getDate().toString().equals(date) && e.getTime().toString().equals(time)) {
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

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.file))) {
            for (Event e : updated) {
                oos.writeObject(e);
            }
        } catch (IOException ignored) {}

        if (deleted) listener.onYesResult();
        else listener.onNoResult();
    }

    private static class AppendableObjectOutputStream extends ObjectOutputStream {
        public AppendableObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }

        @Override
        protected void writeStreamHeader() throws IOException {
            reset();
        }
    }
}
