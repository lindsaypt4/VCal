package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentEventDescriptionBinding;
import edu.vassar.cmpu203.astudio.model.Event;

public class EventDescriptionFragment extends Fragment {

    private FragmentEventDescriptionBinding binding;
    private Listener listener;
    private Event event;

    // Interface for communication with ControllerActivity
    public interface Listener {
        void onReturnToFindOrganization();  // Method to handle back action
    }

    // Static factory method to create a new instance of EventDescriptionFragment
    public static EventDescriptionFragment newInstance(Event event) {
        EventDescriptionFragment eventDescriptionFragment = new EventDescriptionFragment();
        Bundle args = new Bundle();
        args.putSerializable("event", event);  // Store the event as a serializable object
        eventDescriptionFragment.setArguments(args);
        return eventDescriptionFragment;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEventDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Retrieve the event passed via arguments
        if (getArguments() != null) {
            event = (Event) getArguments().getSerializable("event");
        }

        if (event != null) {
            // Populate UI elements with event data
            binding.eventTitle.setText(event.getTitle());
            binding.organizationName.setText(event.getOrganization().getName());
            binding.location.setText(event.getLocation());
            binding.date.setText(event.getDate().format(java.time.format.DateTimeFormatter.ofPattern("EEEE, MMMM d")));
            binding.time.setText(event.getTime().format(java.time.format.DateTimeFormatter.ofPattern("h:mm a")));
            binding.description.setText(event.getDescription());
        }

        // Set up the back button listener
        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization(); // Notify the listener to handle the back action
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Clean up binding to avoid memory leaks
    }
}
