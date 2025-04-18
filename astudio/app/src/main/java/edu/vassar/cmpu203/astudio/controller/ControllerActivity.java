package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;

public class ControllerActivity extends AppCompatActivity implements
        WelcomeFragment.Listener,
        EventPlannerFragment.Listener,
        FindOrganizationFragment.Listener,
        CreateEventFragment.Listener {

    private MainUI mainUI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());

        // Initially display the WelcomeFragment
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
        EventPlannerFragment eventPlannerFragment = new EventPlannerFragment();
        eventPlannerFragment.setListener(this);
        this.mainUI.displayFragment(eventPlannerFragment);
    }

    @Override
    public void onCreateEventSelected() {
        CreateEventFragment createEventFragment = new CreateEventFragment();
        createEventFragment.setListener(this);
        this.mainUI.displayFragment(createEventFragment);
    }

    @Override
    public void onCancelCreateEvent() {
        onReturnToEventPlanner();
    }

    @Override
    public void onSubmitCreateEvent() {
        // Optional: Could be handled here if needed.
    }

    @Override
    public void onCreateEventClicked() {
        // Handle create event logic here
        // Example: Show a confirmation, create the event, or navigate to another fragment
    }

    @Override
    public void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time) {
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            OrgDatabase.addOrganization(org);
        }

        Event event = new Event(org, eventTitle, description, location, day, time);
        org.addEvent(event);
        onReturnToEventPlanner();
    }

    public void onReturnToEventPlanner() {
        EventPlannerFragment plannerFragment = new EventPlannerFragment();
        plannerFragment.setListener(this);
        this.mainUI.displayFragment(plannerFragment);
    }

    @Override
    public void onMainScreenSelected() {
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }
}

