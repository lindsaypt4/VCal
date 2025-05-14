package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Organization;

/**
 * Interface for UI of organization descriptions.
 * Handle user interactions from the OrganizationDescriptionFragment.
 */
public interface OrganizationDescriptionUI {

    /**
     * Called when the user wants to return to the Find Organization screen.
     */
    void onReturnToFindOrganization();

    /**
     * Called when the user subscribes or unsubscribes to/from an organization.
     *
     * @param organization   The organization whose subscription state has changed.
     * @param isSubscribed   True if the user subscribed, false if unsubscribed.
     */
    void onToggleSubscription(Organization organization, boolean isSubscribed);
}
