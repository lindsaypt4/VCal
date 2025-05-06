package edu.vassar.cmpu203.astudio.view;

import java.time.LocalDate;
import java.time.LocalTime;

public interface CreateEventUI {
    interface Listener {
        void onAddDetails(String orgName, int orgPin, String eventTitle, String description, String location, LocalDate date, LocalTime time);

        void onCancelCreateEvent();

        void onSubmitCreateEvent();
    }
}
