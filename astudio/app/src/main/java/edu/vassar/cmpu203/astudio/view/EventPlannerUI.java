package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Event;

public interface EventPlannerUI {
    void onCreateEventSelected(String orgName, int orgPin);
    void onReturnToWelcomeFragment();
    void onEditEventSelected(Event event); // Navigate to edit screen
}
