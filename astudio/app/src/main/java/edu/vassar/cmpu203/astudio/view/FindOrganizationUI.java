package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Organization;

/**
 * Interface that defines the methods that the program's user interface should contain.
 */
public interface FindOrganizationUI {

    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {

        /**
         * Notifies the listener that the "Main Screen" button was clicked.
         */
        void onMainScreenSelected();
        //void click
}
