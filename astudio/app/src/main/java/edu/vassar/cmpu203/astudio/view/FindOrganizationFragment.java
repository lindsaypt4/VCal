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

import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;

public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private Listener listener;

    public void setListener(Listener listener) {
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

    private final EventAdapter eventAdapter = new EventAdapter();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        OrgDatabase.loadSampleOrganizations();

        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);

<<<<<<< HEAD
=======


        List<Organization> allOrganizations = OrgDatabase.getAllOrganizations();
        this.organizationAdapter.setOrganizations(allOrganizations);

        // Set up Event RecyclerView
        List<Event> allEvents = OrgDatabase.getAllEvents();
        this.eventAdapter.updateEvents(allEvents);

>>>>>>> 6e4282aecf2279ede1be98979409701e12729b47
        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        updateOrganizationList(false);
        updateEventsList(false);

        binding.subscribedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateOrganizationList(isChecked);
            updateEventsList(isChecked);
            binding.searchView.setQuery("", false); // Clear search when checkbox changes
        });

        this.binding.button.setOnClickListener(v -> handleReturnToMainScreen());

        // Set up search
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
        List<Event> events = showSubscribedOnly
                ? OrgDatabase.getSubscribedEvents()
                : OrgDatabase.getAllEvents();

        eventAdapter.setEvents(events);
    }

    private void filterEvents(String query) {
        boolean showSubscribedOnly = binding.subscribedCheckBox.isChecked();
        List<Event> allEvents = showSubscribedOnly
                ? OrgDatabase.getSubscribedEvents()
                : OrgDatabase.getAllEvents();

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

    private void handleReturnToMainScreen() {
        if (listener != null) {
            listener.onMainScreenSelected();
        }
    }

    public interface Listener {
        void onOrganizationSelected(String orgName, String orgDescription);
        void onMainScreenSelected();
    }
}
