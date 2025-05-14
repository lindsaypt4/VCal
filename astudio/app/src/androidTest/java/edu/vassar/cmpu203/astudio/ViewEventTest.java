package edu.vassar.cmpu203.astudio;


import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;


import com.google.firebase.FirebaseApp;


import org.junit.Before;
import org.junit.Test;


import edu.vassar.cmpu203.astudio.controller.ControllerActivity;


public class ViewEventTest {


    // required - launches the ControllerActivity before each test
    @org.junit.Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);


    @Before
    public void setUp() {
        // Initialize Firebase
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }


    /**
     * Helper method to navigate to the FindOrganizationFragment and view event details.
     */
    private void navigateToViewEvent() {
        // 1: Navigate to FindOrganizationFragment
        Espresso.onView(ViewMatchers.withId(R.id.mainScreenButton)).perform(ViewActions.click());


        // 2: Click on an event in the RecyclerView to view its details
        Espresso.onView(ViewMatchers.withId(R.id.AllOrgsRecView))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, ViewActions.click()));
    }


    /**
     * Views the event details and verifies the content.
     */


    @Test
    public void testViewEventDetails() {
        // Navigate to View Event screen (findOrganizationFragment)
        navigateToViewEvent();


        // 3: Verify event details are displayed
        Espresso.onView(ViewMatchers.withId(R.id.eventTitle)).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        Espresso.onView(ViewMatchers.withId(R.id.eventLocation)).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        Espresso.onView(ViewMatchers.withId(R.id.eventDate)).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }


    /**
     * Press the back button and checks that the user returns to the findOrganizationFragment
     */


    @Test
    public void testBackButton() {
        // Navigate to findOrganizationFragment
        navigateToViewEvent();


        // 4: Press the back button
        Espresso.pressBack();


        // 5: Verify user returns to the FindOrganizationFragment
        Espresso.onView(ViewMatchers.withId(R.id.AllOrgsRecView)).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}

