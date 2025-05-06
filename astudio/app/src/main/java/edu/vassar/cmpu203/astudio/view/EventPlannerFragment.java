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

public class EventPlannerFragment extends Fragment {

    private FragmentEventPlannerBinding binding;
    private EventPlannerUI eventPlannerUI;
    private EventAdapter eventAdapter;
    private List<Event> createdEvents = new ArrayList<>();
    private String orgName; // Store organization name

    public void setEventPlannerUI(EventPlannerUI eventPlannerUI) {
        this.eventPlannerUI = eventPlannerUI;
    }

    public static EventPlannerFragment newInstance(String orgName) {
        EventPlannerFragment fragment = new EventPlannerFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);  // Pass org name as argument
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.binding = FragmentEventPlannerBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Get org name from arguments
        if (getArguments() != null) {
            orgName = getArguments().getString("org_name");
        }

        // Set up adapter with click listener
        eventAdapter = new EventAdapter(event -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onEditEventSelected(event); // Navigate to edit screen
            }
        });

        // Display today's date with local time zone formatting
        LocalDate today = LocalDate.now();  // Get the current date
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());  // Get the full weekday name
        String fullDate = today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault()));  // Format the full date

        binding.date.setText(dayOfWeek);  // Update the date TextView with the day of the week
        binding.fullDate.setText(fullDate);  // Update the full date TextView

        // Load created events and display them
        createdEvents = OrgDatabase.getCreatedEvents(); // Use the updated method to get created events
        eventAdapter.setEvents(new ArrayList<>(createdEvents));

        binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.UserCreatedOrgsRecView.setAdapter(eventAdapter);

        // Setup search filtering by event title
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

        // Button actions
        binding.createButton.setOnClickListener(v -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onCreateEventSelected(orgName);  // Pass orgName to create event screen
            }
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (eventPlannerUI != null) eventPlannerUI.onMainScreenSelected();
        });
    }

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
