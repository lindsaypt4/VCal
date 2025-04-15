package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentCreateEventBinding;

public class CreateEventFragment extends Fragment {

    private FragmentCreateEventBinding binding;
    private CreateEventUI.Listener listener;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Initialize binding
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);

        // Ensure the submit button is not null before setting the listener
        if (binding.submitButton != null) {
            binding.submitButton.setOnClickListener(v -> {
                final Editable organizationEditable = binding.orgName.getText();
                final Editable eventTitleEditable = binding.eventTitle.getText();
                final Editable locationEditable = binding.location.getText();
                final Editable descriptionEditable = binding.location.getText();
                final Editable dateEditable = binding.day.getText();
                final Editable timeEditable = binding.time.getText();

                // Check if any field is empty and display a message (optional)
                if (organizationEditable.length() == 0 || eventTitleEditable.length() == 0 ||
                        locationEditable.length() == 0 || dateEditable.length() == 0 ||
                        timeEditable.length() == 0) {
                    // Handle error case
                    Toast.makeText(getActivity(), "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Pass data to listener
                if (listener != null) {
                    listener.onAddDetails(
                            organizationEditable.toString(),
                            eventTitleEditable.toString(),
                            descriptionEditable.toString(),
                            locationEditable.toString(),
                            dateEditable.toString(),
                            timeEditable.toString()
                    );

                    // Show success message
                    Toast.makeText(getActivity(), "Event added successfully!", Toast.LENGTH_SHORT).show();

                    // Clear the form fields after submission
                    clearFormFields();
                }
            });
        }

        return binding.getRoot();
    }

    public void setListener(final CreateEventUI.Listener listener) {
        this.listener = listener;
    }

    // Helper method to clear the form fields
    private void clearFormFields() {
        binding.orgName.setText("");
        binding.eventTitle.setText("");
        binding.location.setText("");
        binding.day.setText("");
        binding.time.setText("");
    }
}
