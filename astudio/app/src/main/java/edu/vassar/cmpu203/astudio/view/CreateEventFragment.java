package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.databinding.FragmentCreateEventBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;

public class CreateEventFragment extends Fragment {

    private FragmentCreateEventBinding binding;
    private CreateEventUI.Listener listener;
    private OrganizationAdapter organizationAdapter;
    private EventAdapter eventAdapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Set up Organization RecyclerView
        List<Organization> sampleOrgs = OrgDatabase.getAllOrganizations();
        organizationAdapter = new OrganizationAdapter(sampleOrgs);

        // Set up Event RecyclerView
        List<Event> allEvents = OrgDatabase.getAllEvents();
        eventAdapter = new EventAdapter(allEvents);

        // Button click listeners
        binding.submitButton.setOnClickListener(v -> handleSubmit());
        binding.cancelButton.setOnClickListener(v -> handleCancel());
    }

    private void handleSubmit() {
        String orgName = binding.orgName.getText().toString();
        String eventTitle = binding.eventTitle.getText().toString();
        String description = binding.description.getText().toString();
        String location = binding.location.getText().toString();
        String date = binding.day.getText().toString();  // Renamed to 'date' as per previous context
        String time = binding.time.getText().toString();

        // Create a new event and add it to the database
        Event event = new Event(new Organization(orgName), eventTitle, description, location, date, time);
        OrgDatabase.addEventToOrganization(orgName, event);

        // Show the event added message
        binding.eventAddedMessage.setVisibility(View.VISIBLE);

        // Update eventAdapter with new event list
        eventAdapter.updateEvents(OrgDatabase.getAllEvents());

        // Notify the listener to return to the event planner screen
        if (listener != null) {
            listener.onReturnToEventPlanner();
        }
    }

    private void handleCancel() {
        // Notify the listener if the user cancels the event creation
        if (listener != null) {
            listener.onCancelCreateEvent();
        }
    }

    public void setListener(CreateEventUI.Listener listener) {
        this.listener = listener;
    }
}
