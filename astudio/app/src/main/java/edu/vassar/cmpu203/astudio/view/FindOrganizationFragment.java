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

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);
        return this.binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Load sample data
        OrgDatabase.loadSampleOrganizations();

        // Set up Organization RecyclerView
        this.binding.AllOrgsRecView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.AllOrgsRecView.setAdapter(this.organizationAdapter);



        List<Organization> allOrganizations = OrgDatabase.getAllOrganizations();
        this.organizationAdapter.setOrganizations(allOrganizations);

        // Set up Event RecyclerView
        List<Event> allEvents = OrgDatabase.getAllEvents();
        this.eventAdapter.updateEvents(allEvents);

        this.binding.subscribedEventsRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        this.binding.subscribedEventsRecyclerView.setAdapter(this.eventAdapter);

        // Click main screen to return to Welcome screen (main screen)
        this.binding.button.setOnClickListener(v -> handleReturnToMainScreen());
    }

    private void handleReturnToMainScreen() {
        if (listener != null) {
            listener.onMainScreenSelected();
        }
    }
}
