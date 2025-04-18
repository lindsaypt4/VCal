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
        CreateEventUI.Listener {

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
        // Switch to the FindOrganizationFragment when student is selected
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);
    }

    @Override
    public void onEventPlannerSelected() {
        // Switch to the EventPlannerFragment when event planner is selected
        EventPlannerFragment eventPlannerFragment = new EventPlannerFragment();
        eventPlannerFragment.setListener(this);
        this.mainUI.displayFragment(eventPlannerFragment);
    }

    @Override
    public void onCreateEventSelected() {
        // Switch to the CreateEventFragment when create event is selected
        CreateEventFragment createEventFragment = new CreateEventFragment();
        createEventFragment.setListener(this);
        this.mainUI.displayFragment(createEventFragment);
    }

    @Override
    public void onCancelCreateEvent() {
        // When cancel is pressed, return to the EventPlannerFragment
        onReturnToEventPlanner();
    }

    @Override
    public void onAddDetails(String orgName, String eventTitle, String location, String day, String time, String description) {
        // Retrieve existing organization or create a new one if it doesn't exist
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            OrgDatabase.addOrganization(org); // Add the organization to the database
        }

        // Create the new event and add it to the organization
        Event event = new Event(org, eventTitle, location, day, time, description);
        org.addEvent(event);


        // Return to the EventPlannerFragment after event creation
        onReturnToEventPlanner();
    }

    @Override
    public void onMainScreenSelected() {
        // Go back to the WelcomeFragment when Main Screen is selected
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }

    @Override
    public void onReturnToEventPlanner() {
        // Go back to the EventPlannerFragment
        EventPlannerFragment plannerFragment = new EventPlannerFragment();
        plannerFragment.setListener(this);
        this.mainUI.displayFragment(plannerFragment);
    }
}
