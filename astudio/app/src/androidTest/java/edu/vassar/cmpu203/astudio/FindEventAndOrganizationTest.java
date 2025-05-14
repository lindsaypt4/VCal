package edu.vassar.cmpu203.astudio;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.astudio.controller.ControllerActivity;

/**
 * Test class to validate the search functionality for organizations and events.
 * It tests searching for an organization named 'HYPE' and an event titled 'Hip-Hop'.
 */
public class FindEventAndOrganizationTest {

    @Rule
    public ActivityScenarioRule<ControllerActivity> activityRule =
            new ActivityScenarioRule<>(ControllerActivity.class);


    @Before
    public void setUp() {
    }

    /**
     * Test case to search for an organization by name.
     */
    @Test
    public void FindOrgTest() {
        // Navigate to FindOrganizationFragment
        Espresso.onView(ViewMatchers.withId(R.id.button2))
                .perform(ViewActions.click());

        // Type "HYPE" into the search bar to search for organizations
        Espresso.onView(ViewMatchers.withId(R.id.searchView))
                .perform(ViewActions.typeText("HYPE"), ViewActions.closeSoftKeyboard());

        // Check if the "HYPE" organization is listed in the RecyclerView
        Espresso.onView(ViewMatchers.withText("HYPE"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Test case to search for an event by title ('Hip-Hop').
     * It checks if the event appears after entering the title into the search bar.
     */
    @Test
    public void FindEventTest() {
        // Navigate to FindOrganizationFragment (assuming this is the default view)
        Espresso.onView(ViewMatchers.withId(R.id.button2))
                .perform(ViewActions.click());

        // Type "Hip-Hop" into the search bar to search for events
        Espresso.onView(ViewMatchers.withId(R.id.searchView))
                .perform(ViewActions.typeText("Hip-Hop"), ViewActions.closeSoftKeyboard());

        // Check if the "Hip-Hop" event is listed in the RecyclerView
        Espresso.onView(ViewMatchers.withText("Hip-Hop"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Test case to handle searching with no results.
     */
    @Test
    public void testSearchNoResults() {
        // Navigate to FindOrganizationFragment
        Espresso.onView(ViewMatchers.withId(R.id.button2))
                .perform(ViewActions.click());

        // Type random text that should return no results
        Espresso.onView(ViewMatchers.withId(R.id.searchView))
                .perform(ViewActions.typeText("DoesNotExist"), ViewActions.closeSoftKeyboard());


    }
}
