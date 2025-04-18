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

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;

/**
 * Implements the FindOrganizationUI interface using an Android Fragment.
 */
public class FindOrganizationFragment extends Fragment implements FindOrganizationUI {

    private FragmentFindOrganizationBinding binding;
    private Listener listener;

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter();
    private final EventAdapter eventAdapter = new EventAdapter();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Load sample organizations and events into the database
        OrgDatabase.loadSampleOrganizations();

        // Update the RecyclerViews
        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);

        // Load events from the database and update the event adapter
        List<Event> allEvents = OrgDatabase.getAllEvents();  // Get all events from the database
        this.eventAdapter.updateEvents(allEvents);  // Pass events to the eventAdapter

        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        // Add an OnClickListener to the "Main Screen" button
        this.binding.button.setOnClickListener(v -> handleReturnToMainScreen());
    }


    // Implement the setListener method from FindOrganizationUI

    // Handle returning to the main screen
    private void handleReturnToMainScreen() {
        if (listener != null) {
            listener.onMainScreenSelected();  // Trigger onMainScreenSelected() to navigate
        }
    }

}
