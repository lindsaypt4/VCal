package edu.vassar.cmpu203.astudio.view;

public interface CreateEventUI {
    interface Listener {
        // Called when the user submits the event details
        void onAddDetails(String orgName, String eventTitle, String location, String day, String time, String description);

        // Called when the user cancels the event creation
        void onCancelCreateEvent();

        // Called when the user returns to the event planner
        void onReturnToEventPlanner();
    }
}
