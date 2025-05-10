package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import edu.vassar.cmpu203.astudio.databinding.FragmentEventPlannerBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;

/**
 * Fragment for event planners to view, search, and manage events they created.
 * Includes date display, search functionality, and navigation to create/edit events.
 */
public class EventPlannerFragment extends Fragment {

    private FragmentEventPlannerBinding binding;
    private EventPlannerUI eventPlannerUI;
    private EventAdapter eventAdapter;
    private List<Event> createdEvents = new ArrayList<>();
    private String orgName; // The name of the organization managing the events

    /**
     * Sets the UI callback interface for user interaction.
     *
     * @param eventPlannerUI The UI interface to notify.
     */
    public void setEventPlannerUI(EventPlannerUI eventPlannerUI) {
        this.eventPlannerUI = eventPlannerUI;
    }

    /**
     * Creates a new instance of EventPlannerFragment with the given organization name.
     *
     * @param orgName The name of the organization.
     * @return A new instance of EventPlannerFragment.
     */
    public static EventPlannerFragment newInstance(String orgName) {
        EventPlannerFragment fragment = new EventPlannerFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * Inflates the layout for the fragment.
     *
     * @param inflater           The layout inflater.
     * @param container          The parent view to attach the UI to.
     * @param savedInstanceState A previously saved state, if any.
     * @return The root view for this fragment.
     */
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.binding = FragmentEventPlannerBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    /**
     * Called after the view is created. Sets up UI elements, event list, and listeners.
     *
     * @param view               The root view.
     * @param savedInstanceState Previously saved state.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            orgName = getArguments().getString("org_name");
        }

        // Set up RecyclerView adapter with click handler
        eventAdapter = new EventAdapter(event -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onEditEventSelected(event);
            }
        });

        // Display today's date
        LocalDate today = LocalDate.now();
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
        String fullDate = today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault()));
        binding.date.setText(dayOfWeek);
        binding.fullDate.setText(fullDate);

        // Load and display events
        createdEvents = OrgDatabase.getCreatedEvents();
        eventAdapter.setEvents(new ArrayList<>(createdEvents));
        binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.UserCreatedOrgsRecView.setAdapter(eventAdapter);

        // Set up search functionality
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterCreatedEventsByTitle(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterCreatedEventsByTitle(newText);
                return true;
            }
        });

        // Set up button listeners
        binding.createButton.setOnClickListener(v -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onCreateEventSelected(orgName);
            }
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onMainScreenSelected();
            }
        });
    }

    /**
     * Filters the list of created events by the given title query and updates the view.
     *
     * @param query The query to filter event titles by.
     */
    private void filterCreatedEventsByTitle(String query) {
        List<Event> filtered = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            filtered.addAll(createdEvents);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Event event : createdEvents) {
                String title = event.getTitle();
                if (title != null && title.toLowerCase().contains(lowerQuery)) {
                    filtered.add(event);
                }
            }
        }
        eventAdapter.setEvents(filtered);
    }
}
