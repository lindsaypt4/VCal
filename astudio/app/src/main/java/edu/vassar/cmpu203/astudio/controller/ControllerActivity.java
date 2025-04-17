package edu.vassar.cmpu203.astudio.controller;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import edu.vassar.cmpu203.astudio.R;
import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.EventDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.view.CreateEventFragment;
import edu.vassar.cmpu203.astudio.view.CreateEventUI;
import edu.vassar.cmpu203.astudio.view.FindOrganization;
import edu.vassar.cmpu203.astudio.view.MainUI;
import edu.vassar.cmpu203.astudio.view.OrganizationAdapter;

public class ControllerActivity extends AppCompatActivity implements FindOrganization.Listener  {

    ArrayList<Organization> organizations = new ArrayList<>();

    private MainUI mainUI;
    private final MainBinding binding;
    private EventDatabase eventDatabase;

    @Override
    public void onCreate (Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_find_organization);
        RecyclerView recyclerView = findViewById(R.id.AllOrgsRecView);

        //sample data
        ArrayList<Organization> orgs = new ArrayList<>();

            orgs.add(new Organization("VC++"));
            orgs.add(new Organization("ASA"));
            orgs.add(new Organization("Vassar Greens"));
            orgs.add(new Organization("ViCE Music"));
            orgs.add(new Organization("Burlesque"));

       //layout manager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // set adapter
        OrganizationAdapter adapter = new OrganizationAdapter(this, organizations);
        recyclerView.setAdapter(adapter);

        this.mainUI = new MainUI(this);
        this.eventDatabase = new EventDatabase(); // Initialize the EventDatabase

        // Initialize and display the CreateEventFragment
        CreateEventFragment createEventFragment = new CreateEventFragment();
        createEventFragment.setListener((CreateEventUI.Listener) this); // Set the listener to this activity

        this.mainUI.displayFragment(createEventFragment);

        setContentView(this.mainUI.getRootView());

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

    // for create event screen
    public void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time) {
        // Create a new Event object with the provided details
        Event newEvent = new Event(orgName, eventTitle, description, location, day, time);
        eventDatabase.addEvent(newEvent);

    }

    public void showSubscribedOrgs (){
        // listener holds all the methods the controller will call
        // when user interacts with UI, listener will tell controller
        // controller will go to database


    }
}
