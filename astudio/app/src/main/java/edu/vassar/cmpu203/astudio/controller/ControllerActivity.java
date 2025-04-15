//package edu.vassar.cmpu203.astudio.controller;
//
//import android.os.Bundle;
//import androidx.appcompat.app.AppCompatActivity;
//
//import edu.vassar.cmpu203.astudio.view.CreateEventFragment;
//import edu.vassar.cmpu203.astudio.view.MainUI;
//import edu.vassar.cmpu203.astudio.view.CreateEventUI;
//import edu.vassar.cmpu203.astudio.model.Event;
//import edu.vassar.cmpu203.astudio.model.EventDatabase;
////
////public class ControllerActivity extends AppCompatActivity implements CreateEventUI.Listener {
////
////    private MainUI mainUI;
////    private EventDatabase eventDatabase;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
////        super.onCreate(savedInstanceState);
////
////        this.mainUI = new MainUI(this);
////        this.eventDatabase = new EventDatabase(); // Initialize the EventDatabase
////
////        // Initialize and display the CreateEventFragment
////        CreateEventFragment createEventFragment = new CreateEventFragment();
////        createEventFragment.setListener(this); // Set the listener to this activity
////
////        this.mainUI.displayFragment(createEventFragment);
////
////        setContentView(this.mainUI.getRootView());
//    }
////
////    @Override
////    public void onAddDetails(String orgName, String eventTitle, String description, String location, String day, String time) {
////        // Create a new Event object with the provided details
////        Event newEvent = new Event(orgName, eventTitle, description, location, day, time);
////
////        eventDatabase.addEvent(newEvent);
////
////    }
//}
