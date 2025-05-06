package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;

public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private FindOrganizationUI.Listener listener;

    public void setListener(FindOrganizationUI.Listener listener) {
        this.listener = listener;
    }

    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter(new OrganizationAdapter.Listener() {
        @Override
        public void onOrganizationClicked(Organization organization) {
            if (listener != null) {
                listener.onOrganizationSelected(organization.getName(), organization.getOrgDescription());
            }
        }
    });

    private final EventAdapter eventAdapter = new EventAdapter(new EventAdapter.OnEventClickListener() {
        @Override
        public void onEventClick(Event event) {
            if (listener != null) {
                listener.onEventSelected(event.getTitle());
            }
        }
    });

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Set current date in local format
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE", Locale.getDefault());
        SimpleDateFormat fullDateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());

        String currentDate = dateFormat.format(new Date());
        String currentFullDate = fullDateFormat.format(new Date());

        binding.date.setText(currentDate);
        binding.fullDate.setText(currentFullDate);

        OrgDatabase.loadDatabase(getContext()); // Load the database

        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);

        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        updateOrganizationList(false);
        updateEventsList(false);

        binding.subscribedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateOrganizationList(isChecked);
            updateEventsList(isChecked);
            binding.searchView.setQuery("", false);  // Reset search query
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (listener != null) listener.onMainScreenSelected();
        });

        this.binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterEvents(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterEvents(newText);
                return true;
            }
        });
    }

    private void updateOrganizationList(boolean showSubscribedOnly) {
        List<Organization> organizations = showSubscribedOnly
                ? OrgDatabase.getSubscribedOrgs()
                : OrgDatabase.getAllOrganizations();

        organizationAdapter.setOrganizations(organizations);
    }

    private void updateEventsList(boolean showSubscribedOnly) {
        List<Event> events;
        if (showSubscribedOnly) {
            events = getEventsForSubscribedOrgs(); // Get events only for subscribed organizations
        } else {
            events = OrgDatabase.getAllEvents(); // Get all events (created and subscribed)
        }

        eventAdapter.setEvents(events);
    }

    private List<Event> getEventsForSubscribedOrgs() {
        List<Event> filteredEvents = new ArrayList<>();

        // Loop through each subscribed organization and add its events
        for (Organization org : OrgDatabase.getSubscribedOrgs()) {
            filteredEvents.addAll(org.getEvents());
        }

        // Remove duplicate events, if any, by using a HashSet
        Set<Event> uniqueEvents = new HashSet<>(filteredEvents);
        return new ArrayList<>(uniqueEvents);
    }

    private void filterEvents(String query) {
        boolean showSubscribedOnly = binding.subscribedCheckBox.isChecked();
        List<Event> allEvents;

        if (showSubscribedOnly) {
            allEvents = getEventsForSubscribedOrgs(); // Filter events by subscribed organizations
        } else {
            allEvents = OrgDatabase.getAllEvents(); // Get all events
        }

        if (query == null || query.trim().isEmpty()) {
            eventAdapter.setEvents(allEvents);
            return;
        }

        String lowerQuery = query.toLowerCase();
        List<Event> filtered = new ArrayList<>();
        for (Event event : allEvents) {
            if (event.getTitle() != null && event.getTitle().toLowerCase().contains(lowerQuery)) {
                filtered.add(event);
            }
        }

        eventAdapter.setEvents(filtered);
    }
}
