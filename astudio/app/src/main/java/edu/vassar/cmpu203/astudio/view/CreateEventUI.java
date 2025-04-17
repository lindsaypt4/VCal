package edu.vassar.cmpu203.astudio.view;


public interface CreateEventUI {
    interface Listener {
        void onAddDetails(String orgName, String eventTitle, String location, String day, String time, String description);
        void onCancelCreateEvent();  // This will trigger the cancel button action
    }


    void setListener(final Listener listener);
}

