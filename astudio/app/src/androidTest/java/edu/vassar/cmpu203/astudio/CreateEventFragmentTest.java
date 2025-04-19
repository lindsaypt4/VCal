package edu.vassar.cmpu203.astudio;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.astudio.controller.ControllerActivity;

public class CreateEventFragmentTest {

    @Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);

    // Sample create event
    private final String orgName = "Vassar Coders";
    private final String eventTitle = "Code Jam";
    private final String description = "A 3-hour hackathon";
    private final String location = "Rocky 300";
    private final String date = "04/20/2025";
    private final String time = "5:00 PM";


    @Test
    public void createEventTest() {

        // Click the create event button (assuming it's on main screen)
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());

        // Fill out the form
        typeText(R.id.orgName, orgName);
        typeText(R.id.eventTitle, eventTitle);
        typeText(R.id.description, description);
        typeText(R.id.location, location);
        typeText(R.id.day, date);
        typeText(R.id.time, time);

        // Submit the event
        Espresso.onView(ViewMatchers.withId(R.id.submitButton))
                .perform(ViewActions.click());

        // Ccheck if event title is now visible
        Espresso.onView(ViewMatchers.withText(eventTitle))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.replaceText(text), ViewActions.closeSoftKeyboard());
    }
}
