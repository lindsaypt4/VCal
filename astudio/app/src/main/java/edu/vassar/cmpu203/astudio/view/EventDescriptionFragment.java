package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.time.format.DateTimeFormatter;

import edu.vassar.cmpu203.astudio.databinding.FragmentEventDescriptionBinding;
import edu.vassar.cmpu203.astudio.model.Event;

public class EventDescriptionFragment extends Fragment {

    private FragmentEventDescriptionBinding binding;
    private EventDescriptionUI listener;
    private Event event;

    public static EventDescriptionFragment newInstance(Event event) {
        EventDescriptionFragment eventDescriptionFragment = new EventDescriptionFragment();
        Bundle args = new Bundle();
        args.putSerializable("event", event);
        eventDescriptionFragment.setArguments(args);
        return eventDescriptionFragment;
    }

    public void setListener(EventDescriptionUI listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEventDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            event = (Event) getArguments().getSerializable("event");
        }

        if (event != null) {
            binding.eventTitle.setText(event.getTitle());
            binding.organizationName.setText(event.getOrganization().getName());
            binding.location.setText(event.getLocation());
            binding.date.setText(event.getDate().format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));
            binding.time.setText(event.getTime().format(DateTimeFormatter.ofPattern("h:mm a")));
            binding.description.setText(event.getDescription());
        }

        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
