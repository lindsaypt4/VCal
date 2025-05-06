package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class ControllerActivity extends AppCompatActivity implements
        WelcomeFragment.Listener,
        FindOrganizationFragment.Listener,
        CreateEventFragment.Listener,
        OrganizationDescriptionFragment.Listener,
        EditEventFragment.Listener,
        EventPlannerUI,
        EventDescriptionFragment.Listener,
        PasscodeFragment.Listener {

    private MainUI mainUI;
    private String lastUsedOrgName; // Track the current org name

    private final Map<String, OrganizationDescriptionFragment> orgDescriptionFragments = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());

        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    @Override
    public void onStudentSelected() {
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);
    }

    @Override
    public void onEventPlannerSelected() {
        PasscodeFragment passcodeFragment = new PasscodeFragment();
        passcodeFragment.setListener(this);
        this.mainUI.displayFragment(passcodeFragment);
    }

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
            EventPlannerFragment plannerFragment = EventPlannerFragment.newInstance(lastUsedOrgName);
            plannerFragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(plannerFragment);
        } else {
            Toast.makeText(this, "Invalid passcode. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackSelected() {
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    @Override
    public void onCancelCreateEvent() {
        onReturnToEventPlanner();
    }

    @Override
    public void onSubmitCreateEvent() {
        onReturnToEventPlanner();
    }

    @Override
    public void onReturnToFindOrganization() {
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);
    }

    @Override
    public void onAddDetails(String orgName, int orgPin, String eventTitle, String description, String location, LocalDate date, LocalTime time) {
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            org.setPin(orgPin);
            OrgDatabase.addOrganization(org);
        }

        Event event = new Event(org, eventTitle, description, location, date, time);
        org.addEvent(event);
        OrgDatabase.addUserCreatedEvent(event);

        this.lastUsedOrgName = orgName;
        onReturnToEventPlanner();
    }

    public void onReturnToEventPlanner() {
        if (this.lastUsedOrgName != null) {
            EventPlannerFragment plannerFragment = EventPlannerFragment.newInstance(this.lastUsedOrgName);
            plannerFragment.setEventPlannerUI(this);
            this.mainUI.displayFragment(plannerFragment);
        }
    }

    @Override
    public void onMainScreenSelected() {
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    // Add this field at the top of the class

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
        this.mainUI.displayFragment(fragment);
    }

    @Override
    public void onConfirmEdit(Event originalEvent, Event updatedEvent) {
        OrgDatabase.updateUserCreatedEvent(originalEvent, updatedEvent);
        onReturnToEventPlanner();
    }

    @Override
    public void onCancelEdit() {
        onReturnToEventPlanner();
    }

    @Override
    public void onEditEventSelected(Event event) {
        EditEventFragment editEventFragment = EditEventFragment.newInstance(event);
        editEventFragment.setListener(this);
        this.mainUI.displayFragment(editEventFragment);
    }

    @Override
    public void onCreateEventSelected(String orgName) {
        Organization org = OrgDatabase.getOrganization(orgName);
        int orgPin = (org != null) ? org.getPin() : 0; // Default to 0 or handle null case appropriately

        CreateEventFragment createEventFragment = CreateEventFragment.newInstance(orgName, orgPin);
        createEventFragment.setListener(this);
        this.mainUI.displayFragment(createEventFragment);
    }

    @Override
    public void onDeleteEvent(Event eventToDelete) {
        OrgDatabase.deleteEvent(eventToDelete);
        onReturnToEventPlanner();
    }

    @Override
    public void onEventSelected(String eventTitle) {
        // Fetch event from database using the event title
        Event event = OrgDatabase.getEventByTitle(eventTitle);

        if (event != null) {
            // Show event details in EventDescriptionFragment
            EventDescriptionFragment eventDescriptionFragment = EventDescriptionFragment.newInstance(event);
            eventDescriptionFragment.setListener(this);
            this.mainUI.displayFragment(eventDescriptionFragment);
        } else {
            Toast.makeText(this, "Event not found.", Toast.LENGTH_SHORT).show();
        }
    }

}
