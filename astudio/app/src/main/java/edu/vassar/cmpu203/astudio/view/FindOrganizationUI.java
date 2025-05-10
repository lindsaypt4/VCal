package edu.vassar.cmpu203.astudio.view;

public interface FindOrganizationUI {
    interface Listener {
        void onReturnToWelcomeFragment();
        void onOrganizationSelected(String organizationName, String organizationDescription);
        void onEventSelected(String eventTitle);
    }
}
