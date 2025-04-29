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
        // When Student is clicked, it displays the FindOrganizaions (Student) Fragment
        //create a field at top  to save instance (so that when u click on
        // an event, it'll go back to your original spot)
         FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);
    }

    @Override
    public void onEventPlannerSelected() {
        // When Event Planner is clicked, it displays the EventPlanner Fragment
        EventPlannerFragment eventPlannerFragment = new EventPlannerFragment();
        eventPlannerFragment.setListener(this);
        this.mainUI.displayFragment(eventPlannerFragment);
    }

    @Override
    public void onCreateEventSelected() {
        // When Create event is clicked, it displays the CreateEvent Fragment
        CreateEventFragment createEventFragment = new CreateEventFragment();
        createEventFragment.setListener(this);
        this.mainUI.displayFragment(createEventFragment);
    }

    @Override
    public void onCancelCreateEvent() {
        // Cancelling to create an event returns to the EventPlanner Fragment
        onReturnToEventPlanner();
    }

    @Override
    public void onSubmitCreateEvent() {
        // When user submits a created event
    }

    @Override
    public void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time) {
        // Adds event to the database based on the organizaion name. If the org is already in the database, add it to the org, otherwise
        // make a new org and add the event
        Organization org = OrgDatabase.getOrganization(orgName);
        if (org == null) {
            org = new Organization(orgName);
            OrgDatabase.addOrganization(org);
        }

        Event event = new Event(org, eventTitle, description, location, day, time);
        org.addEvent(event);
        OrgDatabase.addUserCreatedEvent(event);

        // Navigate back to the EventPlanner Fragment once submitted
        onReturnToEventPlanner();
    }

    public void onReturnToEventPlanner() {
        // Navigate to EventPlanner Fragment
        EventPlannerFragment plannerFragment = new EventPlannerFragment();
        plannerFragment.setListener(this);
        this.mainUI.displayFragment(plannerFragment);
    }

    @Override
    public void onMainScreenSelected() {
        // Navigate to WelcomeFragment
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
        getAssets().open("VCallAllOrgs.csv");
        // returns input stream -> stream of data that can be used as an input; can use any file reading code after
        // reader classes, buffered reader
        //create org libg

    }

}
