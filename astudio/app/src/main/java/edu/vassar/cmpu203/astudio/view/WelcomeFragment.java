package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

/**
 * Fragment representing the welcome screen with options to continue as a student
 * or as an event planner. This is the entry point of the app's user flow.
 */
public class WelcomeFragment extends Fragment {

    private Button studentButton;
    private Button eventPlannerButton;
    private Listener listener;

    /**
     * Interface for handling user interactions on the welcome screen.
     */
    public interface Listener {
        /**
         * Called when the "Student" button is selected.
         */
        void onStudentSelected();

        /**
         * Called when the "Event Planner" button is selected.
         */
        void onEventPlannerSelected();
    }

    /**
     * Assigns a listener to receive interaction callbacks.
     *
     * @param listener The listener that will respond to user input.
     */
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /**
     * Inflates the welcome screen and sets up button interactions.
     *
     * @param inflater           LayoutInflater used to inflate the view.
     * @param container          The parent view to attach to.
     * @param savedInstanceState Previous state of the fragment, if any.
     * @return The root view of the fragment layout.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_welcome, container, false);

        // Initialize buttons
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
