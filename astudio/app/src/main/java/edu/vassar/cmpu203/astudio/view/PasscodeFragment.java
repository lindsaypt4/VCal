package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

public class PasscodeFragment extends Fragment {

    private Listener listener;

    public interface Listener {
        void onBackSelected();
        void onPasscodeSubmitted(String passcode);
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_passcode, container, false);

        Button backButton = view.findViewById(R.id.backButton);
        Button submitButton = view.findViewById(R.id.submitButton);
        EditText passcodeInput = view.findViewById(R.id.passcodeInput);

        backButton.setOnClickListener(v -> {
            if (listener != null) listener.onBackSelected();
        });

        submitButton.setOnClickListener(v -> {
            String passcode = passcodeInput.getText().toString();
            if (listener != null) listener.onPasscodeSubmitted(passcode);
        });

        return view;
    }
}
