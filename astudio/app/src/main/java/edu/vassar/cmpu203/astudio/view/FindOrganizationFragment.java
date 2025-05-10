package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
<<<<<<< HEAD
import android.widget.Toast;
=======

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;

/**
 * A fragment that allows users to browse organizations and events.
 * Users can filter by subscriptions, search for events, and navigate to details.
 */
public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private FindOrganizationUI.Listener listener;

<<<<<<< HEAD
    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter(org -> {
        if (listener != null) listener.onOrganizationSelected(org.getName(), org.getOrgDescription());
    });

    private final EventAdapter eventAdapter = new EventAdapter(event -> {
        if (listener != null) listener.onEventSelected(event.getTitle());
    });

=======
    /**
     * Sets the listener for this fragment to communicate with the controller.
     *
     * @param listener The listener to be notified of user actions.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    public void setListener(FindOrganizationUI.Listener listener) {
        this.listener = listener;
    }

<<<<<<< HEAD
=======
    // Adapter for displaying organizations
    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter(new OrganizationAdapter.Listener() {
        @Override
        public void onOrganizationClicked(Organization organization) {
            if (listener != null) {
                listener.onOrganizationSelected(organization.getName(), organization.getOrgDescription());
            }
        }
    });

    // Adapter for displaying events
    private final EventAdapter eventAdapter = new EventAdapter(event -> {
        if (listener != null) {
            listener.onEventSelected(event.getTitle());
        }
    });

    /**
     * Inflates the layout for the fragment.
     *
     * @param inflater           The layout inflater.
     * @param container          The container for the fragment's UI.
     * @param savedInstanceState Saved state from a previous instance.
     * @return The root view for this fragment.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Called after the view is created. Initializes UI components and data.
     *
     * @param view               The root view.
     * @param savedInstanceState The saved state.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupDateLabels();
        OrgDatabase.loadDatabase(getContext());
        setupRecyclerViews();
        setupListeners();
        updateViews();
    }

<<<<<<< HEAD
    private void setupDateLabels() {
        binding.date.setText(new SimpleDateFormat("EEEE", Locale.getDefault()).format(new Date()));
        binding.fullDate.setText(new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(new Date()));
    }

    private void setupRecyclerViews() {
        binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.AllOrgsRecView.setAdapter(organizationAdapter);
        binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.subscribedEventsRecyclerView.setAdapter(eventAdapter);
    }

    private void setupListeners() {
        binding.subscribedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateViews();
            binding.searchView.setQuery("", false);
=======
        // Display current date in formatted style
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE", Locale.getDefault());
        SimpleDateFormat fullDateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
        binding.date.setText(dateFormat.format(new Date()));
        binding.fullDate.setText(fullDateFormat.format(new Date()));

        OrgDatabase.loadDatabase(getContext()); // Load orgs from CSV or cache

        // Set up organization RecyclerView
        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);

        // Set up event RecyclerView
        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        // Load all orgs and events by default
        updateOrganizationList(false);
        updateEventsList(false);

        // Handle checkbox toggling between all orgs and subscribed only
        binding.subscribedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateOrganizationList(isChecked);
            updateEventsList(isChecked);
            binding.searchView.setQuery("", false);  // Reset search
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
        });

        // Return to main screen
        binding.mainScreenButton.setOnClickListener(v -> {
            if (listener != null) listener.onReturnToWelcomeFragment();
        });

<<<<<<< HEAD
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
=======
        // Search for events by title
        this.binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterEventsAndOrgs(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText.trim().isEmpty()) updateViews();
                return false;
            }
        });
    }

<<<<<<< HEAD
    private void updateViews() {
        boolean subscribedOnly = binding.subscribedCheckBox.isChecked();
        List<Organization> organizations = subscribedOnly ? OrgDatabase.getSubscribedOrgs() : OrgDatabase.getAllOrganizations();
        List<Event> events = subscribedOnly ? OrgDatabase.getSubscribedEvents() : OrgDatabase.getAllEvents();
        organizationAdapter.setOrganizations(organizations);
        eventAdapter.setEvents(events);
    }

    private void filterEventsAndOrgs(String query) {
        String normalizedQuery = (query != null) ? query.toLowerCase().trim().replaceAll("\\s+", " ") : "";

        List<Event> baseEvents = binding.subscribedCheckBox.isChecked()
                ? OrgDatabase.getSubscribedEvents()
                : OrgDatabase.getAllEvents();

        List<Organization> baseOrgs = binding.subscribedCheckBox.isChecked()
                ? OrgDatabase.getSubscribedOrgs()
                : OrgDatabase.getAllOrganizations();

        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : baseEvents) {
            String title = event.getTitle() != null ? event.getTitle().toLowerCase().trim().replaceAll("\\s+", " ") : "";
            if (title.contains(normalizedQuery)) filteredEvents.add(event);
        }

        List<Organization> filteredOrgs = new ArrayList<>();
        for (Organization org : baseOrgs) {
            String name = org.getName() != null ? org.getName().toLowerCase().trim().replaceAll("\\s+", " ") : "";
            if (name.contains(normalizedQuery)) filteredOrgs.add(org);
        }
=======
    /**
     * Updates the list of organizations displayed based on subscription filter.
     *
     * @param showSubscribedOnly True to show only subscribed orgs, false to show all.
     */
    private void updateOrganizationList(boolean showSubscribedOnly) {
        List<Organization> organizations = showSubscribedOnly
                ? OrgDatabase.getSubscribedOrgs()
                : OrgDatabase.getAllOrganizations();
        organizationAdapter.setOrganizations(organizations);
    }

    /**
     * Updates the list of events displayed based on subscription filter.
     *
     * @param showSubscribedOnly True to show only events from subscribed orgs.
     */
    private void updateEventsList(boolean showSubscribedOnly) {
        List<Event> events = showSubscribedOnly
                ? getEventsForSubscribedOrgs()
                : OrgDatabase.getAllEvents();
        eventAdapter.setEvents(events);
    }

    /**
     * Retrieves all events from subscribed organizations.
     *
     * @return A deduplicated list of events for subscribed orgs.
     */
    private List<Event> getEventsForSubscribedOrgs() {
        List<Event> filteredEvents = new ArrayList<>();
        for (Organization org : OrgDatabase.getSubscribedOrgs()) {
            filteredEvents.addAll(org.getEvents());
        }
        return new ArrayList<>(new HashSet<>(filteredEvents)); // Deduplicate
    }

    /**
     * Filters displayed events by matching the query with event titles.
     *
     * @param query The text input to filter event titles.
     */
    private void filterEvents(String query) {
        boolean showSubscribedOnly = binding.subscribedCheckBox.isChecked();
        List<Event> allEvents = showSubscribedOnly
                ? getEventsForSubscribedOrgs()
                : OrgDatabase.getAllEvents();
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3

        eventAdapter.setEvents(filteredEvents);
        organizationAdapter.setOrganizations(filteredOrgs);

        if (normalizedQuery.length() > 0 && filteredEvents.isEmpty() && filteredOrgs.isEmpty()) {
            Toast.makeText(getContext(), "No events or organizations found.", Toast.LENGTH_SHORT).show();
        }
    }
}
