package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.Toast;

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
 * Fragment for browsing and searching organizations and events.
 * Allows filtering between subscribed and non-subscribed organizations,
 * and supports searching by event title or organization name.
 */
public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private FindOrganizationUI.Listener listener;

    /** Adapter for displaying organizations in the RecyclerView. */
    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter(org -> {
        if (listener != null) listener.onOrganizationSelected(org.getName(), org.getOrgDescription());
    });

    /** Adapter for displaying events in the RecyclerView. */
    private final EventAdapter eventAdapter = new EventAdapter(event -> {
        if (listener != null) listener.onEventSelected(event.getTitle());
    });

    /**
     * Sets the listener to handle UI interactions.
     *
     * @param listener The listener to handle callbacks.
     */
    public void setListener(FindOrganizationUI.Listener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupDateLabels();
        OrgDatabase.loadDatabase(getContext());
        setupRecyclerViews();
        setupListeners();
        updateViews();
    }

    /** Displays the current day and full date in the UI. */
    private void setupDateLabels() {
        binding.date.setText(new SimpleDateFormat("EEEE", Locale.getDefault()).format(new Date()));
        binding.fullDate.setText(new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(new Date()));
    }

    /** Initializes the RecyclerViews for organizations and events. */
    private void setupRecyclerViews() {
        binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.AllOrgsRecView.setAdapter(organizationAdapter);
        binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.subscribedEventsRecyclerView.setAdapter(eventAdapter);
    }

    /** Sets up UI listeners for interactions like checkbox toggling and search. */
    private void setupListeners() {
        binding.subscribedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateViews();
            binding.searchView.setQuery("", false);
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (listener != null) listener.onReturnToWelcomeFragment();
        });

        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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

    /** Updates the RecyclerViews with either all or subscribed organizations and events, depending on the checkbox state. */
    private void updateViews() {
        boolean subscribedOnly = binding.subscribedCheckBox.isChecked();
        List<Organization> organizations = subscribedOnly ? OrgDatabase.getSubscribedOrgs() : OrgDatabase.getAllOrganizations();
        List<Event> events = subscribedOnly ? OrgDatabase.getSubscribedEvents() : OrgDatabase.getAllEvents();
        organizationAdapter.setOrganizations(organizations);
        eventAdapter.setEvents(events);

        // Show toast only if neither events nor organizations are found
        if (organizations.isEmpty() && events.isEmpty()) {
            Toast.makeText(getContext(), "No organizations or events found.", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Filters the list of events and organizations by the given search query.
     *
     * @param query The search text entered by the user.
     */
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

        eventAdapter.setEvents(filteredEvents);
        organizationAdapter.setOrganizations(filteredOrgs);

        // Show toast only if neither events nor organizations are found in search results
        if (normalizedQuery.length() > 0 && filteredEvents.isEmpty() && filteredOrgs.isEmpty()) {
            Toast.makeText(getContext(), "No events or organizations found.", Toast.LENGTH_SHORT).show();
        }
    }
}
