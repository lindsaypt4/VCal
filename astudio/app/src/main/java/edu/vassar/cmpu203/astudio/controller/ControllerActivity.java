package edu.vassar.cmpu203.astudio.controller;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.view.*;

import java.time.LocalDate;
import java.time.LocalTime;

public class ControllerActivity extends AppCompatActivity implements
        WelcomeFragment.Listener,
        EventPlannerFragment.Listener,
        FindOrganizationFragment.Listener,
        CreateEventFragment.Listener,
        OrgDescription.Listener {  // Implement the OrgDescription.Listener here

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
<<<<<<< HEAD
        // When Student is clicked, it displays the FindOrganizations (Student) Fragment
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
=======
        // When Student is clicked, it displays the FindOrganizaions (Student) Fragment
        //create a field at top  to save instance (so that when u click on
        // an event, it'll go back to your original spot)
         FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
>>>>>>> 6e4282aecf2279ede1be98979409701e12729b47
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
        // Submit event action, navigate back to the EventPlanner Fragment
        onReturnToEventPlanner();
    }

    @Override
    public void onAddDetails(String orgName, String eventTitle, String description, String location, LocalDate date, LocalTime time) {
        try {
            // Check if organization already exists in the database
            Organization org = OrgDatabase.getOrganization(orgName);
            if (org == null) {
                org = new Organization(orgName);
                OrgDatabase.addOrganization(org);
            }

            // Create the Event object using the parsed LocalDate and LocalTime
            Event event = new Event(org, eventTitle, description, location, date, time);
            org.addEvent(event); // Add the event to the organization
            OrgDatabase.addUserCreatedEvent(event); // Add event to the user-created event list

            // Navigate back to the EventPlanner Fragment once event is created
            onReturnToEventPlanner();
        } catch (Exception e) {
            // Handle errors such as invalid input
            e.printStackTrace();  // Add your error handling or user feedback here
        }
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
    }

    @Override
    public void onOrganizationSelected(String organizationName, String organizationDescription) {
        // Handle the organization selection and open the description
        OrgDescription orgDescriptionFragment = OrgDescription.newInstance(organizationName, organizationDescription);
        orgDescriptionFragment.setListener(this);  // Set the listener here
        this.mainUI.displayFragment(orgDescriptionFragment);
    }

    @Override
    public void onReturnToFindOrganization() {
        // Navigate to FindOrganizationFragment
        FindOrganizationFragment findOrganizationFragment = new FindOrganizationFragment();
        findOrganizationFragment.setListener(this);
        this.mainUI.displayFragment(findOrganizationFragment);
    }
}
