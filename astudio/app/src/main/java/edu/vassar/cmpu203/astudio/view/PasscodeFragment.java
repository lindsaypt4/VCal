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

public class PasscodeFragment extends Fragment {

    private EditText passcodeEditText;
    private Button submitButton;
    private Button backButton;
    private PasscodeUI listener;

    public void setListener(PasscodeUI listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_passcode, container, false);

        passcodeEditText = view.findViewById(R.id.passcodeInput);
        submitButton = view.findViewById(R.id.submitButton);
        backButton = view.findViewById(R.id.backButton);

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

        backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToWelcomeFragment();
            }
        });

        return view;
    }
}
