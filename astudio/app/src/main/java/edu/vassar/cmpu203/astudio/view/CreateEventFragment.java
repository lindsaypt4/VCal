package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentCreateEventBinding;
import edu.vassar.cmpu203.astudio.model.Event;

public class CreateEventFragment extends Fragment implements CreateEventUI {

    private FragmentCreateEventBinding binding;
    private Listener listener;

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.submitButton.setOnClickListener(v -> handleSubmit());
        binding.cancelButton.setOnClickListener(v -> handleCancel());
    }

    private void handleSubmit() {
        // Binding all of the fields the user inputs
        String orgName = binding.orgName.getText().toString();
        String eventTitle = binding.eventTitle.getText().toString();
        String description = binding.description.getText().toString();
        String location = binding.location.getText().toString();
        String date = binding.day.getText().toString();
        String time = binding.time.getText().toString();

        // Listener takes in the details
        if (listener != null) {
            listener.onAddDetails(orgName, eventTitle, description, location, date, time);
            listener.onSubmitCreateEvent();
        }
    }

    private void handleCancel() {
        // When cancel event is clicked
        if (listener != null) {
            listener.onCancelCreateEvent();
        }
    }
}
