package edu.vassar.cmpu203.astudio.view;

public interface CreateEventUI {
    interface Listener {
        void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time);
        void onCancelCreateEvent();
        void onSubmitCreateEvent(); // Called when event is submitted
    }
}
