package edu.vassar.cmpu203.astudio.controller;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import edu.vassar.cmpu203.astudio.R;
import java.util.ArrayList;
import edu.vassar.cmpu203.astudio.model.Event;

import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.view.CreateEventFragment;
import edu.vassar.cmpu203.astudio.view.CreateEventUI;
import edu.vassar.cmpu203.astudio.view.EventPlannerFragment;
import edu.vassar.cmpu203.astudio.view.FindOrganizationFragment;
import edu.vassar.cmpu203.astudio.view.MainUI;
import edu.vassar.cmpu203.astudio.view.OrganizationAdapter;
import edu.vassar.cmpu203.astudio.view.WelcomeFragment;


public class ControllerActivity extends AppCompatActivity implements
        WelcomeFragment.Listener,
    EventPlannerFragment.Listener,
    FindOrganizationFragment.Listener,
    CreateEventUI.Listener{

    ArrayList<Organization> organizations = new ArrayList<>();

    private MainUI mainUI;

    @Override
    public void onCreate (Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_find_organization);
        RecyclerView recyclerView = findViewById(R.id.AllOrgsRecView);
        setUpOrganizations();

        OrganizationAdapter adapter = new OrganizationAdapter(this, organizations);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        this.mainUI = new MainUI(this);
        setContentView(this.mainUI.getRootView());

        WelcomeFragment welcomeFragment = new WelcomeFragment();
        welcomeFragment.setListener(this);
        this.mainUI.displayFragment(welcomeFragment);
    }
    private void setUpOrganizations() {
        String[] orgNames = getResources().getStringArray(R.array.organization_names);

        for (int i = 0; i < orgNames.length; i++) {  // Corrected the loop condition
            organizations.add(new Organization(orgNames[i]));
        }
    }
    @Override
    public void onSearchOrganization(String orgName) {
        // implement

    }
    @Override
    public void onOrgClicked(Organization organization) {
        // transition to different screen
    }

    @Override
    public void onShowSubscribedOrgs() {

    }


    @Override
    public void onAddDetails(String orgName, String eventTitle, String location, String day, String time, String description) {

    }

    @Override
    public void onCancelCreateEvent() {

    }

    @Override
    public void onCreateEventSelected() {

    }

    @Override
    public void onMainScreenSelected() {

    }

    @Override
    public void onStudentSelected() {
        FindOrganizationFragment findOrgFragment = new FindOrganizationFragment();
        findOrgFragment.setListener(this);
        this.mainUI.displayFragment(findOrgFragment);

    }

    @Override
    public void onEventPlannerSelected() {
        CreateEventFragment createEventFragment = new CreateEventFragment();


    }
}
