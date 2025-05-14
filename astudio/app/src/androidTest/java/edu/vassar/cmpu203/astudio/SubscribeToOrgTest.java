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


public class SubscribeToOrgTest {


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
     * Helper method to navigate to the FindOrganizationFragment and select an organization.
     */
    private void navigateToOrg() {
        // Navigate directly to the FindOrganizationFragment
        Espresso.onView(ViewMatchers.withId(R.id.mainScreenButton)).perform(ViewActions.click());


        // Click on an organization in the RecyclerView
        Espresso.onView(ViewMatchers.withId(R.id.AllOrgsRecView))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, ViewActions.click())); // Click first organization
    }


    /**
     * Test case for subscribing to an organization, reading the description, toggling the subscription, and pressing back.
     */
    @Test
    public void testSubscribeToOrg() {
        // 1: Navigate to an organization
        navigateToOrg();


        // 2: Toggle the subscribe checkbox
        Espresso.onView(ViewMatchers.withId(R.id.subscribedCheckBox)).perform(ViewActions.click());


        // 3: Press the back button to return to FindOrganizationFragment
        Espresso.pressBack();


        // 4: Verify that the organization is visible in the RecyclerView again
        Espresso.onView(ViewMatchers.withId(R.id.AllOrgsRecView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));


    }
}

