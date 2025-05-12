package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.time.format.DateTimeFormatter;

import edu.vassar.cmpu203.astudio.databinding.FragmentEventDescriptionBinding;
import edu.vassar.cmpu203.astudio.model.Event;

/**
 * Fragment for displaying the description of an event.
 * Shows event details: title, organization, location, date, time, and description.
 */
public class EventDescriptionFragment extends Fragment {

    /** View binding for the fragment layout. */
    private FragmentEventDescriptionBinding binding;

    /** Listener interface for handling UI actions from this fragment. */
    private EventDescriptionUI listener;

    /** The event whose details are displayed. */
    private Event event;

    /**
     * Creates a new instance of the fragment with the given event passed as an argument.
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
     * Sets the listener for UI interaction callbacks.
     *
     * @param listener The listener that implements EventDescriptionUI.
     */
    public void setListener(EventDescriptionUI listener) {
        this.listener = listener;
    }

    /**
     * onCreateView() overrides method of the same name from superclass. It's purpose is to
     * inflate the xml layout associated with the fragment.
     *
     * @param inflater object to use to inflate the xml layout (create actual graphical widgets out of the xml declarations)
     * @param container where the graphical widgets will be placed
     * @param savedInstanceState any saved state information to be restored (null if none exists)
     * @return the root of the layout that has just been inflated
     */

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEventDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    /**
     * onViewCreated() overrides method of the same name from superclass. It is called by the
     * android platform after the layout has been inflated, and before the view transitions to the
     * created state.
     *
     * @param view the layout's root view
     * @param savedInstanceState any saved state information to be restored (null if none exists)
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
            binding.date.setText(event.getDate().format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));
            binding.time.setText(event.getTime().format(DateTimeFormatter.ofPattern("h:mm a")));
            binding.description.setText(event.getDescription());
        }

        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization();
            }
        });
    }

    /**
     * Cleans up the binding when the view is destroyed.
     */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
