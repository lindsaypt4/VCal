package edu.vassar.cmpu203.astudio.persistence;

import androidx.annotation.NonNull;

import java.util.List;

import edu.vassar.cmpu203.astudio.model.Event;

public interface PersistenceFacade {

    interface DataListener<T> {
        void onDataReceived(@NonNull T data);
        void onNoDataFound();
    }

    interface BinaryResultListener {
        void onYesResult();
        void onNoResult();
    }

    void saveEvent(@NonNull Event event);

    void loadAllEvents(@NonNull DataListener<List<Event>> listener);

    void getEventByTitleDateTime(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull DataListener<Event> listener);

    void deleteEvent(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull BinaryResultListener listener);
}
