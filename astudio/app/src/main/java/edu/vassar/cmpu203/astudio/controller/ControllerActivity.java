package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());

        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    /* Navigation Events */

    @Override
    public void onStudentSelected() {
        FindOrganizationFragment fragment = new FindOrganizationFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

    @Override
    public void onEventPlannerSelected() {
        PasscodeFragment fragment = new PasscodeFragment();
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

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

    /* Organization Description */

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

    @Override
    public void onCancelCreateEvent() {
        onReturnToEventPlanner();
    }

    @Override
    public void onSubmitCreateEvent() {
        onReturnToEventPlanner();
    }

    /* Edit Event */

    @Override
    public void onEditEventSelected(Event event) {
        EditEventFragment fragment = EditEventFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }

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

    @Override
    public void onCancelEditEvent() {
        onReturnToEventPlanner();
    }

    @Override
    public void onDeleteEvent(Event event) {
        OrgDatabase.deleteEvent(event);
        onReturnToEventPlanner();
    }

    /* Event Description */

    @Override
    public void onEventSelected(String eventTitle) {
        Event event = OrgDatabase.getEventByTitle(eventTitle);
        EventDescriptionFragment fragment = EventDescriptionFragment.newInstance(event);
        fragment.setListener(this);
        this.mainUI.displayFragment(fragment);
    }
}
