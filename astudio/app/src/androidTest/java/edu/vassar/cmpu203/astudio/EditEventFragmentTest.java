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
 * Class to test event editing in the VCalendar app from the EventPlanner perspective.
 */
public class EditEventFragmentTest {


    // required - launches the ControllerActivity before each test
    @org.junit.Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);


    // Event details for testing
    private final String originalEventTitle = "HYPE dance showcase";
    private final String originalEventLocation = "Kenyon";
    private final String originalEventDescription = "Watch us perform";
    private final String originalEventDate = "2025-05-14";
    private final String originalEventTime = "4:30 PM";


    private final String updatedEventTitle = "Updated HYPE dane showcase";
    private final String updatedEventLocation = "New Location";
    private final String updatedEventDescription = "(update) watch us perform";
    private final String updatedEventDate = "2025-06-01";
    private final String updatedEventTime = "2:00 PM";


    /**
     * Runs before each test to set things up.
     */
    @Before
    public void setUp() {
        // initialize Firebase
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }


    /**
     * Helper method to navigate to the Edit Event screen.
     */
    private void navigateToEditEvent() {
        // 1: Click the "Student" button on Welcome screen
        Espresso.onView(ViewMatchers.withId(R.id.button2))
                .perform(ViewActions.click());


        // 2: Enter passcode for HYPE
        typeText(R.id.passcodeInput, "99130");


        // 3: Submit passcode
        Espresso.onView(ViewMatchers.withId(R.id.submitButton))
                .perform(ViewActions.click());


        // 4: Click on existing event in RecyclerView
        Espresso.onView(ViewMatchers.withId(R.id.UserCreatedOrgsRecView))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, ViewActions.click()));
    }


    /**
     * Edits an event and checks that the updated event appears.
     */
    @Test
    public void testEditEvent() {
        // Navigate to eventPlannerFragment
        navigateToEditEvent();


        // 5: Edit event details
        Espresso.onView(ViewMatchers.withId(R.id.eventTitle)).perform(ViewActions.replaceText(updatedEventTitle));
        Espresso.onView(ViewMatchers.withId(R.id.location)).perform(ViewActions.replaceText(updatedEventLocation));
        Espresso.onView(ViewMatchers.withId(R.id.description)).perform(ViewActions.replaceText(updatedEventDescription));
        Espresso.onView(ViewMatchers.withId(R.id.day)).perform(ViewActions.replaceText(updatedEventDate));
        Espresso.onView(ViewMatchers.withId(R.id.time)).perform(ViewActions.replaceText(updatedEventTime));


        // 6: Submit the updated event
        Espresso.onView(ViewMatchers.withId(R.id.submitButton)).perform(ViewActions.click());


        // 7: Verify updated event information
        Espresso.onView(ViewMatchers.withId(R.id.eventTitle)).check(ViewAssertions.matches(ViewMatchers.withText(updatedEventTitle)));
        Espresso.onView(ViewMatchers.withId(R.id.location)).check(ViewAssertions.matches(ViewMatchers.withText(updatedEventLocation)));
        Espresso.onView(ViewMatchers.withId(R.id.description)).check(ViewAssertions.matches(ViewMatchers.withText(updatedEventDescription)));
        Espresso.onView(ViewMatchers.withId(R.id.day)).check(ViewAssertions.matches(ViewMatchers.withText(updatedEventDate)));
        Espresso.onView(ViewMatchers.withId(R.id.time)).check(ViewAssertions.matches(ViewMatchers.withText(updatedEventTime)));
    }


    /**
     * Cancels event editing and checks that the user returns to the event list.
     */
    @Test
    public void testCancelEventEdit() {
        // Navigate to eventPlannerFragment
        navigateToEditEvent();


        // 4: CLick on Cancel button
        Espresso.onView(ViewMatchers.withId(R.id.cancelButton)).perform(ViewActions.click());


        // 5: Check that we're back on eventPlannerFragment
        Espresso.onView(ViewMatchers.withId(R.id.createButton)) // Ensure create button is visible again
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }


    /**
     * Deletes an event and checks that it is removed from the list.
     */
    @Test
    public void testDeleteEvent() {
        // Navigate to eventPlannerFragment
        navigateToEditEvent();


        // 4: Delete the event
        Espresso.onView(ViewMatchers.withId(R.id.deleteEventButton)).perform(ViewActions.click());


        // 5: Verify that the event no longer appears in the RecyclerView
        Espresso.onView(ViewMatchers.withId(R.id.UserCreatedOrgsRecView))
                .perform(RecyclerViewActions.scrollTo(ViewMatchers.hasDescendant(ViewMatchers.withText(originalEventTitle))));


        // Ensure that the event is not found
        Espresso.onView(ViewMatchers.withText(originalEventTitle)).check(ViewAssertions.doesNotExist());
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

