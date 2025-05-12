package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import edu.vassar.cmpu203.astudio.persistence.FirestoreFacade;

import java.util.Arrays;
import java.util.Map;


/**
 * Main controller for the app, responsible for handling navigation between fragments,
 * interfacing with the OrgDatabase, and responding to user interactions.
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

    private MainUI mainUI;
    private String lastUsedOrgName;
    private final Map<String, OrganizationDescriptionFragment> orgDescriptionFragments = new HashMap<>();

    /**
     * Called when the activity is starting.
     *
     * @param savedInstanceState If non-null, this activity is being re-initialized
     * from a previous saved state as given.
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

    /**
     * Called when the student user selects their role.
     * Navigates to the FindOrganizaion fragment
     */

    @Override
    public void onStudentSelected() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called when the event planner role is selected.
     * Navigates to the PasscodeFragment
     */

    @Override
    public void onEventPlannerSelected() {
        PasscodeFragment fragment = new PasscodeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Navigates back to the WelcomeFragment
     */

    @Override
    public void onReturnToWelcomeFragment() {
        WelcomeFragment fragment = new WelcomeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Returns to FindOrganizationFragment
     */

    @Override
    public void onReturnToFindOrganization() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Returns to the EventPlannerFragment using the last accessed organization (organization associated with code)
     */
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
     * Called after a passcode is submitted
     *
     * @param passcode The submitted passcode string.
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
     * Displays the OrganizationDescriptionFragment for the selected organization.
     *
     * @param orgName       The name of the organization.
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
     * Called when the user toggles their subscription to an organization.
     *
     * @param org           The organization being subscribed/unsubscribed to.
     * @param isSubscribed  Whether the organization is now subscribed.
     */

    public void onToggleSubscription(Organization org, boolean isSubscribed) {
        if (isSubscribed) {
            OrgDatabase.addSubscribedOrg(org);
        } else {
            OrgDatabase.removeSubscribedOrg(org);
        }
    }

    /**
     * Called when event planner wants to create an event under the organization
     *
     * @param orgName The org the event is added to
     * @param orgPin the pin associated with the org
     */

    @Override
    public void onCreateEventSelected(String orgName, int orgPin) {
        CreateEventFragment fragment = CreateEventFragment.newInstance(orgName, orgPin);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called when event details are submitted in the CreateEventFragment
     *
     * @param orgName     The name of the organization.
     * @param orgPin      The PIN of the organization.
     * @param title  The title of the event.
     * @param desc The event description.
     * @param location    The location of the event.
     * @param date        The date of the event.
     * @param time        The time of the event.
     */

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
     * Called when the user cancels creating an event.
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

    /**
     * Called when the user selects an event to edit.
     *
     * @param event The selected event to be edited.
     */

    @Override
    public void onEditEventSelected(Event event) {
        EditEventFragment fragment = EditEventFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    /**
     * Called when the user updates the details of an event.
     *
     * @param event     The event being edited.
     * @param title     New title.
     * @param desc      New description.
     * @param location  New location.
     * @param date      New date.
     * @param time      New time.
     */

    @Override
    public void onUpdateEventDetails(Event event, String title, String desc, String location, LocalDate date, LocalTime time) {
        event.setTitle(title);
        event.setDescription(desc);
        event.setLocation(location);
        event.setDate(date);
        event.setTime(time);
    }


    /**
     * Called when the user submits the edited event.
     */

    @Override
    public void onSubmitEditEvent() {
        Toast.makeText(this, "Event details updated successfully!", Toast.LENGTH_SHORT).show();
        onReturnToEventPlanner();
    }

    /**
     * Called when the event planner cancels editing an event.
     */

    @Override
    public void onCancelEditEvent() {
        onReturnToEventPlanner();
    }

    /**
     * Called when the event planner deletes an event.
     *
     * @param event The event to delete.
     */

    @Override
    public void onDeleteEvent(Event event) {
        OrgDatabase.deleteEvent(event);
        onReturnToEventPlanner();
    }

    /**
     * Called when an event is selected by title to display its description.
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
