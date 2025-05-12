package edu.vassar.cmpu203.astudio.persistence;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.astudio.model.Event;

public class FirestoreFacade implements PersistenceFacade {

    private static final String EVENTS_COLLECTION = "events";
    private final CollectionReference eventsCref =
            FirebaseFirestore.getInstance().collection(EVENTS_COLLECTION);

    private String getEventDocId(Event event) {
        return event.getTitle() + "_" + event.getDate() + "_" + event.getTime();
    }

    private String makeDocId(String title, String date, String time) {
        return title + "_" + date + "_" + time;
    }

    @Override
    public void saveEvent(@NonNull Event event) {
        String docId = getEventDocId(event);
        this.eventsCref.document(docId).set(event.toMap());
    }

    @Override
    public void loadAllEvents(@NonNull DataListener<List<Event>> listener) {
        this.eventsCref.get()
                .addOnSuccessListener(qsnap -> {
                    List<Event> events = new ArrayList<>();
                    for (DocumentSnapshot dsnap : qsnap) {
                        events.add(Event.fromMap(dsnap.getData()));
                    }
                    listener.onDataReceived(events);
                })
                .addOnFailureListener(e -> listener.onNoDataFound());
    }

    @Override
    public void getEventByTitleDateTime(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull DataListener<Event> listener) {
        String docId = makeDocId(title, date, time);
        this.eventsCref.document(docId).get()
                .addOnSuccessListener(dsnap -> {
                    if (dsnap.exists()) {
                        listener.onDataReceived(Event.fromMap(dsnap.getData()));
                    } else {
                        listener.onNoDataFound();
                    }
                })
                .addOnFailureListener(e -> listener.onNoDataFound());
    }

    @Override
    public void deleteEvent(@NonNull String title, @NonNull String date, @NonNull String time, @NonNull BinaryResultListener listener) {
        String docId = makeDocId(title, date, time);
        this.eventsCref.document(docId).delete()
                .addOnSuccessListener(unused -> listener.onYesResult())
                .addOnFailureListener(e -> listener.onNoResult());
    }
}
