package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

/**
 * Fragment for the welcome screen (first screen) of the app.
 * User can select as a student or as an event planner.
 */
public class WelcomeFragment extends Fragment {

    /** Button for students. */
    private Button studentButton;

    /** Button for event planners to proceed to passcode fragment. */
    private Button eventPlannerButton;

    /** Listener interface for handling UI events from this fragment. */
    private WelcomeUI listener;

    /**
     * Sets the listener that will respond to user interactions on this fragment.
     *
     * @param listener An implementation of WelcomeUI.
     */
    public void setListener(WelcomeUI listener) {
        this.listener = listener;
    }

    /**
     * onCreateView() overrides method of the same name from superclass. It's purpose is to
     * inflate the xml layout associated with the fragment.
     *
     * @param inflater object to use to inflate the xml layout.
     * @param container where the graphical widgets will be placed.
     * @param savedInstanceState any saved state information to be restored (null if none exists).
     * @return the root of the layout that has just been inflated.
     */

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_welcome, container, false);

        studentButton = view.findViewById(R.id.button2);
        eventPlannerButton = view.findViewById(R.id.button3);

        // Handle student button click
        studentButton.setOnClickListener(v -> {
            if (listener != null) listener.onStudentSelected();
        });

        // Handle event planner button click
        eventPlannerButton.setOnClickListener(v -> {
            if (listener != null) listener.onEventPlannerSelected();
        });

        return view;
    }
}
