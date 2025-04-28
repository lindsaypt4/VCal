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
    private Listener listener;
    private final EventAdapter eventAdapter = new EventAdapter();

    private List<Event> userCreatedEvents = new ArrayList<>(); // Store original list

    public interface Listener {
        void onCreateEventSelected();
        void onMainScreenSelected();
    }

    public void setListener(Listener listener) {
        this.listener = listener;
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

        LocalDate today = LocalDate.now();
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
        String fullDate = today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault()));

        this.binding.date.setText(dayOfWeek);
        this.binding.fullDate.setText(fullDate);

        // Load user-created events
        this.userCreatedEvents = OrgDatabase.getUserCreatedEvents(); // Save original list
        this.eventAdapter.updateEvents(new ArrayList<>(userCreatedEvents));

        // Setup RecyclerView
        this.binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.UserCreatedOrgsRecView.setAdapter(this.eventAdapter);

        // Setup SearchView listener
        this.binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterUserCreatedEventsByOrganization(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterUserCreatedEventsByOrganization(newText);
                return true;
            }
        });

        // Set up navigation buttons
        this.binding.createButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCreateEventSelected();
            }
        });

        this.binding.mainScreenButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMainScreenSelected();
            }
        });
    }

    private void filterUserCreatedEventsByOrganization(String query) {
        List<Event> filtered = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            filtered.addAll(userCreatedEvents); // Show all if query empty
        } else {
            String lowerQuery = query.toLowerCase();
            for (Event event : userCreatedEvents) {
                if (event.getOrganization() != null &&
                        event.getOrganization().getName().toLowerCase().contains(lowerQuery)) {
                    filtered.add(event);
                }
            }
        }

        eventAdapter.updateEvents(filtered);
    }
}
