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

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;

public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private Listener listener;

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter();
    private final EventAdapter eventAdapter = new EventAdapter();
    private List<Event> allEvents = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LocalDate today = LocalDate.now();
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
        String fullDate = today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault()));

        this.binding.date.setText(dayOfWeek);
        this.binding.fullDate.setText(fullDate);

        // Load sample data
        OrgDatabase.loadSampleOrganizations();

        // Set up Organization RecyclerView
        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);

        List<Organization> allOrganizations = OrgDatabase.getAllOrganizations();
        this.organizationAdapter.setOrganizations(allOrganizations);

        // Load all events (including user-created)
        this.allEvents = OrgDatabase.getAllEvents();

        // Set up Event RecyclerView
        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        this.eventAdapter.updateEvents(allEvents);

        // Click main screen to return to Welcome screen (main screen)
        this.binding.button.setOnClickListener(v -> handleReturnToMainScreen());

        // Set up SearchView listener
        this.binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterEventsByOrganization(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterEventsByOrganization(newText);
                return true;
            }
        });
    }

    private void filterEventsByOrganization(String query) {
        List<Event> filtered = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            filtered.addAll(allEvents); // show all if no query
        } else {
            String lowerQuery = query.toLowerCase();
            for (Event event : allEvents) {
                if (event.getOrganization() != null && event.getOrganization().getName().toLowerCase().contains(lowerQuery)) {
                    filtered.add(event);
                }
            }
        }

        eventAdapter.updateEvents(filtered);
    }

    private void handleReturnToMainScreen() {
        if (listener != null) {
            listener.onMainScreenSelected();
        }
    }
}
