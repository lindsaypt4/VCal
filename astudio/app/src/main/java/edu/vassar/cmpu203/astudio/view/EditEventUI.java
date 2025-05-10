package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.vassar.cmpu203.astudio.model.Event;

public interface EditEventUI {
    interface Listener {
        void onUpdateEventDetails(Event event, String title, String description, String location, LocalDate date, LocalTime time);

        void onSubmitEditEvent();

        void onCancelEditEvent();

        void onDeleteEvent(Event event);
    }
}
