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


/**
 * Class to test event creation and cancellation in the VCalendar app from the end user's perspective.
 */
public class CreateEventFragmentTest {


    // required - launches the ControllerActivity before each test
    @org.junit.Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);


    // Event details for testing
    private final String eventTitle = "HYPE Planning Session";
    private final String eventLocation = "College Center";
    private final String eventDescription = "Planning meeting for upcoming show.";
    private final String eventDate = "2025-05-14";
    private final String eventTime = "4:30 PM";


    /**
     * Runs before each test to set things up.
     */
    @Before
    public void setUp() {
        // initialize Firebase
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }


    /**
     * Helper method to navigate to the Create Event screen.
     */
    private void navigateToCreateEvent() {
        // 1: Click the "Student" button on Welcome screen
        Espresso.onView(ViewMatchers.withId(R.id.button2))
                .perform(ViewActions.click());


        // 2: Enter passcode for HYPE
        typeText(R.id.passcodeInput, "99130");


        // 3: Submit passcode
        Espresso.onView(ViewMatchers.withId(R.id.submitButton))
                .perform(ViewActions.click());


        // 4: Tap Create Event button on eventPlannerFragment
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());
    }


    /**
     * Adds an event and checks that it appears in the RecyclerView.
     */
    @Test
    public void testCreateEvent() {
        // Navigate to createEventFragment
        navigateToCreateEvent();


        // 5: Fill out the event form
        typeText(R.id.eventTitle, eventTitle);
        typeText(R.id.location, eventLocation);
        typeText(R.id.description, eventDescription);
        typeText(R.id.day, eventDate);
        typeText(R.id.time, eventTime);


        // 6: Submit event
        Espresso.onView(ViewMatchers.withId(R.id.submitButton))
                .perform(ViewActions.click());


        // 7: Confirm back on eventPlannerFragment
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));


        // 8: Confirm event appears in RecyclerView
        Espresso.onView(ViewMatchers.withId(R.id.UserCreatedOrgsRecView))
                .perform(RecyclerViewActions.scrollTo(
                        ViewMatchers.hasDescendant(ViewMatchers.withText(eventTitle))
                ));


        Espresso.onView(ViewMatchers.withText(eventTitle))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }


    /**
     * Cancels event creation and checks that the user returns to the Event Planner screen.
     */
    @Test
    public void testCancelEventCreation() {
        // Navigate to createEventFragment
        navigateToCreateEvent();


        // 4: Tap Cancel button
        Espresso.onView(ViewMatchers.withId(R.id.cancelButton))
                .perform(ViewActions.click());


        // 5: Check that we're back on eventPlannerFragment
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }


    /**
     * Helper method to type in text into an input field and close the soft keyboard.
     *
     * @param viewId the identifier of the input field to type the text into.
     * @param text the text to be typed.
     */
    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.typeText(text));
        Espresso.closeSoftKeyboard();
    }
}

