package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

/**
 * Fragment that prompts the user to enter a passcode for accessing organization-specific tools.
 * Includes logic for submitting or navigating back from the screen.
 */
public class PasscodeFragment extends Fragment {

    private Listener listener;

    /**
     * Listener interface for handling user actions in the PasscodeFragment.
     */
    public interface Listener {
        /**
         * Called when the user taps the back button.
         */
        void onBackSelected();

        /**
         * Called when the user submits a passcode.
         *
         * @param passcode The passcode entered by the user.
         */
        void onPasscodeSubmitted(String passcode);
    }

    /**
     * Sets the listener that responds to user interactions.
     *
     * @param listener The listener to be notified of actions.
     */
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /**
     * Inflates the view and sets up button click behavior.
     *
     * @param inflater           The LayoutInflater used to inflate the view.
     * @param container          The parent view to attach to.
     * @param savedInstanceState The previous state, if available.
     * @return The root view of the inflated layout.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_passcode, container, false);

        Button backButton = view.findViewById(R.id.backButton);
        Button submitButton = view.findViewById(R.id.submitButton);
        EditText passcodeInput = view.findViewById(R.id.passcodeInput);

        // Navigate back when the back button is pressed
        backButton.setOnClickListener(v -> {
            if (listener != null) listener.onBackSelected();
        });

        // Submit passcode when the submit button is pressed
        submitButton.setOnClickListener(v -> {
            String passcode = passcodeInput.getText().toString();
            if (listener != null) listener.onPasscodeSubmitted(passcode);
        });

        return view;
    }
}
