package edu.vassar.cmpu203.astudio.view;


import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;


import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.databinding.FragmentCreateEventBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;


public class CreateEventFragment extends Fragment {


    private FragmentCreateEventBinding binding;
    private CreateEventUI.Listener listener;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);


        if (binding.submitButton != null) {
            binding.submitButton.setOnClickListener(v -> {
                final Editable orgEditable = binding.orgName.getText();
                final Editable eventTitleEditable = binding.eventTitle.getText();
                final Editable locationEditable = binding.location.getText();
                final Editable dateEditable = binding.day.getText();
                final Editable timeEditable = binding.time.getText();


                // Check if any required field is empty
                if (orgEditable.length() == 0 || eventTitleEditable.length() == 0 ||
                        locationEditable.length() == 0 || dateEditable.length() == 0 ||
                        timeEditable.length() == 0) {
                    Toast.makeText(getActivity(), "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                    return;
                }


                // Create a new Event object with provided details
                Event event = new Event(
                        eventTitleEditable.toString(),
                        orgEditable.toString(),
                        locationEditable.toString(),
                        dateEditable.toString(),
                        timeEditable.toString()
                );


                // Add event to the organization
                OrgDatabase.addEventToOrganization(orgEditable.toString(), event);


                // Show success message and navigate back
                Toast.makeText(getActivity(), "Event added successfully!", Toast.LENGTH_SHORT).show();


                // Delay the fragment transaction to navigate after toast display
                new Handler().postDelayed(() -> {
                    if (getActivity() != null) {
                        getActivity().getSupportFragmentManager().beginTransaction()
                                .replace(R.id.fragmentContainerView, new EventPlannerFragment())
                                .commit();
                    }
                }, 1000);


                // Clear form fields after submission
                clearFormFields();
            });
        }


        // Cancel button logic
        binding.cancelButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelCreateEvent();
            }
        });


        return binding.getRoot();
    }


    // Listener setter to pass events back to the parent UI
    public void setListener(final CreateEventUI.Listener listener) {
        this.listener = listener;
    }


    // Clear the form fields after submitting an event
    private void clearFormFields() {
        binding.orgName.setText("");
        binding.eventTitle.setText("");
        binding.location.setText("");
        binding.day.setText("");
        binding.time.setText("");
    }
}

