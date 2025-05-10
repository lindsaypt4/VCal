package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
<<<<<<< HEAD

import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;

=======
/**
 * Main controller for the app, responsible for handling navigation between fragments,
 * interfacing with the OrgDatabase, and responding to user interactions.
 */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
public class ControllerActivity extends AppCompatActivity implements
        WelcomeUI,
        FindOrganizationUI.Listener,
        CreateEventUI.Listener,
        OrganizationDescriptionUI,
        EditEventUI.Listener,
        EventPlannerUI,
        EventDescriptionUI,
        PasscodeUI {

    private MainUI mainUI;
    private String lastUsedOrgName;
    private final Map<String, OrganizationDescriptionFragment> orgDescriptionFragments = new HashMap<>();

    /**
     * Called when the activity is starting.
     *
     * @param savedInstanceState If non-null, this activity is being re-initialized
     * from a previous saved state as given here.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());

        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

<<<<<<< HEAD
    /* Navigation Events */

=======
    /**
     * Called when the student user selects their role.
     * Navigates to the organization search screen.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    @Override
    public void onStudentSelected() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called when the event planner role is selected.
     * Navigates to the passcode entry screen.
     */
    @Override
    public void onEventPlannerSelected() {
        PasscodeFragment fragment = new PasscodeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called after a passcode is submitted to verify access.
     *
     * @param passcode The submitted passcode string.
     */
    @Override
    public void onReturnToWelcomeFragment() {
        WelcomeFragment fragment = new WelcomeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    @Override
    public void onReturnToFindOrganization() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    public void onReturnToEventPlanner() {
        if (this.lastUsedOrgName != null) {
            Organization org = OrgDatabase.getOrganization(lastUsedOrgName);
            int orgPin = (org != null) ? org.getPin() : 0;

            EventPlannerFragment fragment = EventPlannerFragment.newInstance(lastUsedOrgName, orgPin);
            fragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(fragment);
        }
    }

    /* Passcode */

    @Override
    public void onPasscodeSubmitted(String passcode) {
        passcode = passcode.trim();
        Organization matchedOrg = null;

        for (Organization org : OrgDatabase.getAllOrganizations()) {
            if (org.getPin() != null && org.getPin().equals(Integer.parseInt(passcode))) {
                matchedOrg = org;
                break;
            }
        }

        if (matchedOrg != null) {
            this.lastUsedOrgName = matchedOrg.getName();
            int matchedPin = matchedOrg.getPin();

            EventPlannerFragment fragment = EventPlannerFragment.newInstance(lastUsedOrgName, matchedPin);
            fragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(fragment);
        } else {
            Toast.makeText(this, "Invalid passcode. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

<<<<<<< HEAD
    /* Organization Description */

=======
    /**
     * Called when the user opts to return to the main screen.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    @Override
    public void onOrganizationSelected(String orgName, String orgDescription) {
        OrganizationDescriptionFragment fragment = orgDescriptionFragments.get(orgName);

        if (fragment == null) {
            fragment = OrganizationDescriptionFragment.newInstance(orgName, orgDescription);
            fragment.setListener(this);
            orgDescriptionFragments.put(orgName, fragment);
        }

        this.mainUI.displayFragment(fragment);
    }

    public void onToggleSubscription(Organization org, boolean isSubscribed) {
        if (isSubscribed) {
            OrgDatabase.addSubscribedOrg(org);
        } else {
            OrgDatabase.removeSubscribedOrg(org);
        }
    }

    /* Create Event */

    @Override
    public void onCreateEventSelected(String orgName, int orgPin) {
        CreateEventFragment fragment = CreateEventFragment.newInstance(orgName, orgPin);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    @Override
    public void onAddDetails(String orgName, int orgPin, String title, String desc, String location, LocalDate date, LocalTime time) {
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            org.setPin(orgPin);
            OrgDatabase.addOrganization(org);
        }

        Event event = new Event(org, title, desc, location, date, time);
        org.addEvent(event);
        OrgDatabase.addCreatedEvent(event);

        this.lastUsedOrgName = orgName;
        onReturnToEventPlanner();
    }

    /**
     * Called when the user cancels event creation.
     */
    @Override
    public void onCancelCreateEvent() {
        onReturnToEventPlanner();
    }

    /**
     * Called when the user submits a new event.
     */
    @Override
    public void onSubmitCreateEvent() {
        onReturnToEventPlanner();
    }

<<<<<<< HEAD
    /* Edit Event */
=======
    /**
     * Returns to the organization search screen.
     */
    @Override
    public void onReturnToFindOrganization() {
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);
    }
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3

    /**
     * Called when event details are submitted in the Create Event screen.
     *
     * @param orgName     The name of the organization.
     * @param orgPin      The PIN of the organization.
     * @param eventTitle  The title of the event.
     * @param description The event description.
     * @param location    The location of the event.
     * @param date        The date of the event.
     * @param time        The time of the event.
     */
    @Override
<<<<<<< HEAD
    public void onEditEventSelected(Event event) {
        EditEventFragment fragment = EditEventFragment.newInstance(event);
        fragment.setListener(this);
=======
    public void onAddDetails(String orgName, int orgPin, String eventTitle, String description, String location, LocalDate date, LocalTime time) {
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            org.setPin(orgPin);
            OrgDatabase.addOrganization(org);
        }

        Event event = new Event(org, eventTitle, description, location, date, time);
        org.addEvent(event);
        OrgDatabase.addCreatedEvent(event);

        this.lastUsedOrgName = orgName;
        onReturnToEventPlanner();
    }

    /**
     * Returns to the Event Planner screen using the last accessed organization.
     */
    public void onReturnToEventPlanner() {
        if (this.lastUsedOrgName != null) {
            EventPlannerFragment plannerFragment = EventPlannerFragment.newInstance(this.lastUsedOrgName);
            plannerFragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(plannerFragment);
        }
    }

    /**
     * Navigates back to the main welcome screen.
     */
    @Override
    public void onMainScreenSelected() {
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    /**
     * Displays the organization description screen for the selected organization.
     *
     * @param organizationName        The name of the organization.
     * @param organizationDescription The description of the organization.
     */
    @Override
    public void onOrganizationSelected(String organizationName, String organizationDescription) {
        OrganizationDescriptionFragment fragment = orgDescriptionFragments.get(organizationName);

        // Only create a new instance if it's not already cached
        if (fragment == null) {
            fragment = OrganizationDescriptionFragment.newInstance(organizationName, organizationDescription);
            fragment.setListener(this);
            orgDescriptionFragments.put(organizationName, fragment);
        }

        // Now display the existing or cached fragment
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called when an edited event is confirmed and should be saved.
     *
     * @param originalEvent The original event before editing.
     * @param updatedEvent  The updated event with new data.
     */
    @Override
    public void onUpdateEventDetails(Event event, String title, String desc, String location, LocalDate date, LocalTime time) {
        event.setTitle(title);
        event.setDescription(desc);
        event.setLocation(location);
        event.setDate(date);
        event.setTime(time);
    }

    @Override
    public void onSubmitEditEvent() {
        Toast.makeText(this, "Event details updated successfully!", Toast.LENGTH_SHORT).show();
        onReturnToEventPlanner();
    }

    /**
     * Called when the user cancels editing an event.
     */
    @Override
    public void onCancelEditEvent() {
        onReturnToEventPlanner();
    }

    /**
     * Called when the user selects an event to edit.
     *
     * @param event The selected event to be edited.
     */
    @Override
<<<<<<< HEAD
    public void onDeleteEvent(Event event) {
        OrgDatabase.deleteEvent(event);
        onReturnToEventPlanner();
    }


=======
    public void onEditEventSelected(Event event) {
        EditEventFragment editEventFragment = EditEventFragment.newInstance(event);
        editEventFragment.setListener(this);
        this.mainUI.displayFragment(editEventFragment);
    }

    /**
     * Called when the user initiates creation of a new event.
     *
     * @param orgName The name of the organization hosting the event.
     */
    @Override
    public void onCreateEventSelected(String orgName) {
        Organization org = OrgDatabase.getOrganization(orgName);
        int orgPin = (org != null) ? org.getPin() : 0; // Default to 0 or handle null case appropriately

        CreateEventFragment createEventFragment = CreateEventFragment.newInstance(orgName, orgPin);
        createEventFragment.setListener(this);
        this.mainUI.displayFragment(createEventFragment);
    }

    /**
     * Called when an event is deleted.
     *
     * @param eventToDelete The event to be deleted.
     */
    @Override
    public void onDeleteEvent(Event eventToDelete) {
        OrgDatabase.deleteEvent(eventToDelete);
        onReturnToEventPlanner();
    }

    /**
     * Called when a specific event is selected to view its details.
     *
     * @param eventTitle The title of the selected event.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    @Override
    public void onEventSelected(String eventTitle) {
        Event event = OrgDatabase.getEventByTitle(eventTitle);
        EventDescriptionFragment fragment = EventDescriptionFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }
}
