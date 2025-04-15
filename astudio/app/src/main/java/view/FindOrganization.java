package view;

import model.Organization;

/**
 * Interface that defines the methods that the program's user interface should contain.
 */
public interface FindOrganization {

    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {

        void onSearchOrganization(String orgName);

        void onOrgClicked(Organization organization);
    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    void setListener(final Listener listener);

}
