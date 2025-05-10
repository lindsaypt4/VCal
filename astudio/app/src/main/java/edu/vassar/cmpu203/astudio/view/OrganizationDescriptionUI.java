package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Organization;

public interface OrganizationDescriptionUI {
    void onReturnToFindOrganization();  // Method to handle back action
    void onToggleSubscription(Organization organization, boolean isSubscribed);  // Method for subscription toggle
}
