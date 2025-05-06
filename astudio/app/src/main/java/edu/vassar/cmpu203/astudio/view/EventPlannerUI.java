package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Event;

public interface EventPlannerUI {
    void onCreateEventSelected(String orgName);
    void onMainScreenSelected();
    void onEditEventSelected(Event event); // Navigate to edit screen
}
