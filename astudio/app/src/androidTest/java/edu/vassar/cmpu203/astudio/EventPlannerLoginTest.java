package edu.vassar.cmpu203.astudio;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import com.google.firebase.FirebaseApp;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.astudio.controller.ControllerActivity;

/**
 * Test class to validate the login functionality of the Event Planner.
 * It simulates a user logging into the Event Planner screen using a valid passcode.
 */
public class EventPlannerLoginTest {

    /**
     * ControllerActivity for testing.
     */
    @Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);

    /**
     * Initializes Firebase before running the tests. Ensures that Firebase is set up properly.
     */
    @Before
    public void setUp() {
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }

    /**
     * Test case to simulate logging into the Event Planner.
     * It validates that the Event Planner screen loads after entering the correct passcode.
     */
    @Test
    public void testAccessEventPlanner() {
        // Click the "Event Planner" button on the welcome screen
        Espresso.onView(ViewMatchers.withId(R.id.button3))
                .perform(ViewActions.click());

        // Enter the passcode (assuming valid org pin is "12345")
        Espresso.onView(ViewMatchers.withId(R.id.passcodeInput))
                .perform(ViewActions.typeText("12345"), ViewActions.closeSoftKeyboard());

        // Click the submit button to log in
        Espresso.onView(ViewMatchers.withId(R.id.submitButton))
                .perform(ViewActions.click());

        // Confirm that the Event Planner screen loads by checking if the date view is displayed
        Espresso.onView(ViewMatchers.withId(R.id.date))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
