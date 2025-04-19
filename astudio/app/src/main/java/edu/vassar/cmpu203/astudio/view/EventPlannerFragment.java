package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import edu.vassar.cmpu203.astudio.databinding.FragmentEventPlannerBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;

public class EventPlannerFragment extends Fragment {

    private FragmentEventPlannerBinding binding;
    private Listener listener;

    private final EventAdapter eventAdapter = new EventAdapter();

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

        // Load all events: user-created + organization events
        List<Event> allEvents = OrgDatabase.getUserCreatedEvents();
        this.eventAdapter.updateEvents(allEvents);

        // Setup RecyclerView
        this.binding.UserCreatedOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.UserCreatedOrgsRecView.setAdapter(this.eventAdapter);

        // Set up navigate to main screen button and create event button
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

}