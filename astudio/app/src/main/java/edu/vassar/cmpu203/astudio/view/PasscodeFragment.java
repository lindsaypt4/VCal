package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

/**
 * Fragment for entering a passcode. It includes a text input field,
 * a submit button to submit the passcode, and a back button to return to the welcome screen.
 */
public class PasscodeFragment extends Fragment {

    /** Input field for the user to enter the passcode. */
    private EditText passcodeEditText;

    /** Button to submit the entered passcode. */
    private Button submitButton;

    /** Button to navigate back to the welcome screen. */
    private Button backButton;

    /** Listener interface for handling UI events from this fragment. */
    private PasscodeUI listener;

    /**
     * Sets the listener to handle events from this fragment.
     *
     * @param listener An implementation of {@link PasscodeUI}.
     */
    public void setListener(PasscodeUI listener) {
        this.listener = listener;
    }


    /**
     * onCreateView() overrides method of the same name from superclass. It's purpose is to
     * inflate the xml layout associated with the fragment.
     *
     * @param inflater object to use to inflate the xml layout
     * @param container where the graphical widgets will be placed
     * @param savedInstanceState any saved state information to be restored (null if none exists)
     * @return the root of the layout that has just been inflated
     */

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_passcode, container, false);

        passcodeEditText = view.findViewById(R.id.passcodeInput);
        submitButton = view.findViewById(R.id.submitButton);
        backButton = view.findViewById(R.id.backButton);

        // Handle submit button click
        submitButton.setOnClickListener(v -> {
            String passcode = passcodeEditText.getText().toString().trim();

            if (TextUtils.isEmpty(passcode)) {
                Toast.makeText(getContext(), "Please enter a passcode.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (listener != null) {
                listener.onPasscodeSubmitted(passcode);
            }
        });

        // Handle back button click
        backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToWelcomeFragment();
            }
        });

        return view;
    }
}
