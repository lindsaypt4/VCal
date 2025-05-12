package edu.vassar.cmpu203.astudio.view;

/**
 * Interface for handling user interactions from WelcomeFragment.
 * Respond to role selection on the welcome screen.
 */
public interface WelcomeUI {

    /**
     * Called when the user selects the "Student" option.
     */
    void onStudentSelected();

    /**
     * Called when the user selects the "Event Planner" option.
     */
    void onEventPlannerSelected();
}
