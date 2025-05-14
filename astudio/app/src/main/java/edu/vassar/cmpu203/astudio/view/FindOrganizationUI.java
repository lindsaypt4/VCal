package edu.vassar.cmpu203.astudio.view;

/**
 * UI interface for the interactions on FindOrganizationFragment.
 */
public interface FindOrganizationUI {

    /**
     * Listener interface for handling UI events triggered from FindOrganizationFragment.
     */
    interface Listener {
        /**
         * Called when the user chooses to return to the welcome screen.
         */
        void onReturnToWelcomeFragment();

        /**
         * Called when the user selects an organization from the list.
         *
         * @param organizationName        the name of the selected organization
         * @param organizationDescription the description of the selected organization
         */
        void onOrganizationSelected(String organizationName, String organizationDescription);

        /**
         * Called when the user selects an event from the list.
         *
         * @param eventTitle the title of the selected event
         */
        void onEventSelected(String eventTitle);
    }
}
