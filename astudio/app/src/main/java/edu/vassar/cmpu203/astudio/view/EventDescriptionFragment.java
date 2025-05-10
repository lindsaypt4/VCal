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

/**
 * A Fragment that displays detailed information about a selected event,
 * including title, date, time, location, description, and organization name.
 */
public class EventDescriptionFragment extends Fragment {

    private FragmentEventDescriptionBinding binding;
    private Listener listener;
    private Event event;

    /**
     * Interface for communication with the hosting controller (e.g., ControllerActivity).
     */
    public interface Listener {
        /**
         * Called when the user taps the back button to return to the organization list.
         */
        void onReturnToFindOrganization();
    }

    /**
     * Factory method to create a new instance of EventDescriptionFragment with the given event.
     *
     * @param event The event to display.
     * @return A new instance of EventDescriptionFragment.
     */
    public static EventDescriptionFragment newInstance(Event event) {
        EventDescriptionFragment eventDescriptionFragment = new EventDescriptionFragment();
        Bundle args = new Bundle();
        args.putSerializable("event", event);
        eventDescriptionFragment.setArguments(args);
        return eventDescriptionFragment;
    }

    /**
     * Sets the listener that handles user actions from this fragment.
     *
     * @param listener The listener to notify.
     */
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /**
     * Inflates the layout for this fragment.
     *
     * @param inflater           The LayoutInflater object to inflate views.
     * @param container          The parent view that this fragment's UI should attach to.
     * @param savedInstanceState If non-null, fragment is being re-constructed.
     * @return The root view for the fragment's UI.
     */
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEventDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Called after the view has been created. Initializes UI components with event data.
     *
     * @param view               The root view.
     * @param savedInstanceState The saved state, if any.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            event = (Event) getArguments().getSerializable("event");
        }

        if (event != null) {
            binding.eventTitle.setText(event.getTitle());
            binding.organizationName.setText(event.getOrganization().getName());
            binding.location.setText(event.getLocation());
            binding.date.setText(event.getDate().format(java.time.format.DateTimeFormatter.ofPattern("EEEE, MMMM d")));
            binding.time.setText(event.getTime().format(java.time.format.DateTimeFormatter.ofPattern("h:mm a")));
            binding.description.setText(event.getDescription());
        }

        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization();
            }
        });
    }

    /**
     * Called when the view is destroyed. Cleans up the binding to prevent memory leaks.
     */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
