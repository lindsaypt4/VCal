
package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.persistence.FirestoreFacade;
import edu.vassar.cmpu203.astudio.persistence.PersistenceFacade;
import edu.vassar.cmpu203.astudio.view.*;

/**
 * ControllerActivity is the main activity of the app that manages user interactions and
 * navigates between various UI fragments. It acts as the controller in for
 * (UI fragments) and the model (OrgDatabase and events).
 */


public class ControllerActivity extends AppCompatActivity implements
        WelcomeUI,
        FindOrganizationUI.Listener,
        CreateEventUI.Listener,
        OrganizationDescriptionUI,
        EditEventUI.Listener,
        EventPlannerUI,
        EventDescriptionUI,
        PasscodeUI {

    /** Main UI handler for fragment display */
    private MainUI mainUI;

    /** Keeps track of the last organization the user interacted with */
    private String lastUsedOrgName;

    /** organization description fragments to avoid recreation */
    private final Map<String, OrganizationDescriptionFragment> orgDescriptionFragments = new HashMap<>();

    /** Facade for data persistence operations */
    private PersistenceFacade persistenceFacade;

    /**
     * Initializes the controller, sets up the main UI, loads events from Firestore,
     * and displays the welcome screen.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());
        this.persistenceFacade = new FirestoreFacade();

        // Load events from Firestore
        this.persistenceFacade.loadEvents(new PersistenceFacade.DataListener<List<Event>>() {
            @Override
            public void onDataReceived(@NonNull List<Event> events) {
                for (Event event : events) {
                    Organization org = OrgDatabase.getOrganization(event.getOrganization().getName());
                    if (org == null) {
                        org = new Organization(event.getOrganization().getName());
                        org.setPin(event.getOrganization().getPin());
                        OrgDatabase.addOrganization(org);
                    }
                    org.addEvent(event);
                    OrgDatabase.addCreatedEvent(event);
                }
                Log.d("ControllerActivity", "Events loaded successfully from Firestore.");
            }

            @Override
            public void onNoDataFound() {
                Log.d("ControllerActivity", "No events found in Firestore.");
            }
        });

        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    /** Callback when the student role is selected, navigates to organization search. */
    @Override
    public void onStudentSelected() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /** Callback when the event planner role is selected, navigates to passcode input. */
    @Override
    public void onEventPlannerSelected() {
        PasscodeFragment fragment = new PasscodeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /** Navigates back to the welcome screen. */
    @Override
    public void onReturnToWelcomeFragment() {
        WelcomeFragment fragment = new WelcomeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /** Navigates back to the organization search screen. */
    @Override
    public void onReturnToFindOrganization() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /** Navigates back to the event planner screen using the last accessed organization. */
    public void onReturnToEventPlanner() {
        if (this.lastUsedOrgName != null) {
            Organization org = OrgDatabase.getOrganization(lastUsedOrgName);
            int orgPin = (org != null) ? org.getPin() : 0;

            EventPlannerFragment fragment = EventPlannerFragment.newInstance(lastUsedOrgName, orgPin);
            fragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(fragment);
        }
    }

    /**
     * Verifies the passcode entered by the user and navigates to the appropriate event planner UI.
     *
     * @param passcode The passcode entered by the user.
     */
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

    /**
     * Displays the description screen for the selected organization.
     *
     * @param orgName        The name of the organization.
     * @param orgDescription The description of the organization.
     */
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

    /**
     * Updates the subscription status for the given organization.
     *
     * @param org          The organization.
     * @param isSubscribed True if the organization is being subscribed to, false otherwise.
     */
    public void onToggleSubscription(Organization org, boolean isSubscribed) {
        if (isSubscribed) {
            OrgDatabase.addSubscribedOrg(org);
        } else {
            OrgDatabase.removeSubscribedOrg(org);
        }
    }

    /** Displays the Create Event UI for a given organization. */
    @Override
    public void onCreateEventSelected(String orgName, int orgPin) {
        CreateEventFragment fragment = CreateEventFragment.newInstance(orgName, orgPin);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Creates a new event and adds it to the organization's list and persistence layer.
     */
    @Override
    public void onAddDetails(String orgName, int orgPin, String title, String desc, String location, LocalDate date, LocalTime time) {
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            org.setPin(orgPin);
            OrgDatabase.addOrganization(org);
        }

        String id = UUID.randomUUID().toString();
        Event event = new Event(id, org, title, desc, location, date, time);
        org.addEvent(event);
        OrgDatabase.addCreatedEvent(event);
        this.persistenceFacade.saveEvent(event);

        this.lastUsedOrgName = orgName;
        onReturnToEventPlanner();
    }

    /** Handles cancellation of event creation and navigates back. */
    @Override
    public void onCancelCreateEvent() {
        onReturnToEventPlanner();
    }

    /** Handles successful submission of event creation and navigates back. */
    @Override
    public void onSubmitCreateEvent() {
        onReturnToEventPlanner();
    }

    /** Opens the Edit Event screen with the selected event. */
    @Override
    public void onEditEventSelected(Event event) {
        EditEventFragment fragment = EditEventFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Updates the event with new values and saves it to the persistence layer.
     */
    @Override
    public void onUpdateEventDetails(Event event, String title, String desc, String location, LocalDate date, LocalTime time) {
        event.setTitle(title);
        event.setDescription(desc);
        event.setLocation(location);
        event.setDate(date);
        event.setTime(time);
        this.persistenceFacade.saveEvent(event);
    }

    /** Confirms edit submission and navigates back with a toast notification. */
    @Override
    public void onSubmitEditEvent() {
        Toast.makeText(this, "Event details updated successfully!", Toast.LENGTH_SHORT).show();
        onReturnToEventPlanner();
    }

    /** Cancels the edit and navigates back. */
    @Override
    public void onCancelEditEvent() {
        onReturnToEventPlanner();
    }

    /** Deletes the given event from both the local model and the persistence layer. */
    @Override
    public void onDeleteEvent(Event event) {
        OrgDatabase.deleteEvent(event);
        this.persistenceFacade.deleteEvent(event);
        onReturnToEventPlanner();
    }

    /**
     * Displays the event description for the selected event.
     *
     * @param eventTitle The title of the selected event.
     */
    @Override
    public void onEventSelected(String eventTitle) {
        Event event = OrgDatabase.getEventByTitle(eventTitle);
        EventDescriptionFragment fragment = EventDescriptionFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }
}
