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
    private String orgName;
    private int orgPin;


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

    public static EventPlannerFragment newInstance(String orgName, int orgPin) {
        EventPlannerFragment fragment = new EventPlannerFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);
        args.putInt("org_pin", orgPin);
        fragment.setArguments(args);
        return fragment;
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
        binding = FragmentEventPlannerBinding.inflate(inflater, container, false);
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
            orgName = getArguments().getString("org_name");
            orgPin = getArguments().getInt("org_pin");
        }

        binding.OrgNameText.setText(orgName);

        // Set up RecyclerView adapter with click handler
        eventAdapter = new EventAdapter(event -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onEditEventSelected(event);
            }
        });

        // Display today's date
        LocalDate today = LocalDate.now();
        binding.date.setText(today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault()));
        binding.fullDate.setText(today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault())));

        // Load and display events
        createdEvents = OrgDatabase.getCreatedEventsForOrg(orgName);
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
                eventPlannerUI.onCreateEventSelected(orgName, orgPin);
            }
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onReturnToWelcomeFragment();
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
