package edu.vassar.cmpu203.astudio.controller;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.view.CreateEventFragment;
import edu.vassar.cmpu203.astudio.view.CreateEventUI;
import edu.vassar.cmpu203.astudio.view.EventPlannerFragment;
import edu.vassar.cmpu203.astudio.view.FindOrganizationFragment;
import edu.vassar.cmpu203.astudio.view.MainUI;
import edu.vassar.cmpu203.astudio.view.WelcomeFragment;


public class ControllerActivity extends AppCompatActivity implements
        WelcomeFragment.Listener,
        EventPlannerFragment.Listener,
        FindOrganizationFragment.Listener,
        CreateEventUI.Listener {


    private MainUI mainUI;
    private ArrayList<Organization> organizations = new ArrayList<>();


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
        EventPlannerFragment eventPlannerFragment = new EventPlannerFragment();
        eventPlannerFragment.setListener(this);
        this.mainUI.displayFragment(eventPlannerFragment);
    }


    @Override
    public void onCreateEventSelected() {
        CreateEventFragment createEventFragment = new CreateEventFragment();
        createEventFragment.setListener(this); // Correctly set listener
        this.mainUI.displayFragment(createEventFragment);
    }


    @Override
    public void onCancelCreateEvent() {
        EventPlannerFragment eventPlannerFragment = new EventPlannerFragment();
        eventPlannerFragment.setListener(this);
        this.mainUI.displayFragment(eventPlannerFragment);
    }


    @Override
    public void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time) {
        // Implement event creation or processing logic here if needed
    }


    @Override
    public void onMainScreenSelected() {
        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }


    public void onSearchOrganization(String orgName) {

    }


    public void onOrgClicked(Organization organization) {

    }


    public void onShowSubscribedOrgs() {

    }
}

