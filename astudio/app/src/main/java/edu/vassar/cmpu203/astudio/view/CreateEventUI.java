package edu.vassar.cmpu203.astudio.view;

public interface CreateEventUI {

    interface Listener {
        void onAddDetails(String orgName, String eventTitle, String location, String day, String time, String string);
        // void onCancelEvent(); This will be implemented once merged
    }

    void setListener(final Listener listener);
}
