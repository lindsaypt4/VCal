package edu.vassar.cmpu203.astudio.view;

/**
 * Interface defining the contract between the FindOrganizationFragment and the controller (e.g., ControllerActivity).
 * Allows the fragment to notify the controller when the user interacts with organizations or events.
 */
public interface FindOrganizationUI {

    /**
     * Listener for handling user actions in the FindOrganizationFragment.
     */
    interface Listener {
<<<<<<< HEAD
        void onReturnToWelcomeFragment();
=======

        /**
         * Called when the user chooses to return to the main welcome screen.
         */
        void onMainScreenSelected();

        /**
         * Called when the user selects an organization to view more details.
         *
         * @param organizationName        The name of the selected organization.
         * @param organizationDescription The description of the selected organization.
         */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
        void onOrganizationSelected(String organizationName, String organizationDescription);

        /**
         * Called when the user selects an event to view more information about.
         *
         * @param eventTitle The title of the selected event.
         */
        void onEventSelected(String eventTitle);
    }
}
