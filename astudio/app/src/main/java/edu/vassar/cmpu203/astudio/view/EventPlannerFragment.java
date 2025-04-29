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

    private List<Event> userCreatedEvents = new ArrayList<>();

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

        // Display today's date
        LocalDate today = LocalDate.now();
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
        String fullDate = today.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.getDefault()));

        binding.date.setText(dayOfWeek);
        binding.fullDate.setText(fullDate);

        // Load user-created events and display them
        userCreatedEvents = OrgDatabase.getUserCreatedEvents();
        eventAdapter.setEvents(new ArrayList<>(userCreatedEvents));

        binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.UserCreatedOrgsRecView.setAdapter(eventAdapter);

        // Setup search filtering by event title
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterUserCreatedEventsByTitle(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterUserCreatedEventsByTitle(newText);
                return true;
            }
        });

        // Button actions
        binding.createButton.setOnClickListener(v -> {
            if (listener != null) listener.onCreateEventSelected();
        });

        binding.mainScreenButton.setOnClickListener(v -> {
            if (listener != null) listener.onMainScreenSelected();
        });
    }

    // Filters events by title only (case-insensitive)
    private void filterUserCreatedEventsByTitle(String query) {
        List<Event> filtered = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            filtered.addAll(userCreatedEvents);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Event event : userCreatedEvents) {
                String title = event.getTitle();
                if (title != null && title.toLowerCase().contains(lowerQuery)) {
                    filtered.add(event);
                }
            }
        }

        eventAdapter.setEvents(filtered);
    }
}
