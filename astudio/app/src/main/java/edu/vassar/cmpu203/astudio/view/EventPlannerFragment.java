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
    private String orgName;
    private int orgPin;

    public void setEventPlannerUI(EventPlannerUI eventPlannerUI) {
        this.eventPlannerUI = eventPlannerUI;
    }

    public static EventPlannerFragment newInstance(String orgName, int orgPin) {
        EventPlannerFragment fragment = new EventPlannerFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);
        args.putInt("org_pin", orgPin);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEventPlannerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            orgName = getArguments().getString("org_name");
            orgPin = getArguments().getInt("org_pin");
        }

        binding.OrgNameText.setText(orgName);

        eventAdapter = new EventAdapter(event -> {
            if (eventPlannerUI != null) {
                eventPlannerUI.onEditEventSelected(event);
            }
        });

        LocalDate today = LocalDate.now();
        binding.date.setText(today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault()));
        binding.fullDate.setText(today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault())));

        createdEvents = OrgDatabase.getCreatedEventsForOrg(orgName);
        eventAdapter.setEvents(new ArrayList<>(createdEvents));

        binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.UserCreatedOrgsRecView.setAdapter(eventAdapter);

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
