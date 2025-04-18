package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.R;

public class EventPlannerFragment extends Fragment {

    private Button createEventButton;
    private Button mainScreenButton;
    private Listener listener;

    public interface Listener {
        void onCreateEventSelected();
        void onMainScreenSelected();
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event_planner, container, false);

        createEventButton = view.findViewById(R.id.createButton);
        mainScreenButton = view.findViewById(R.id.mainScreenButton);

        createEventButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCreateEventSelected();
            }
        });

        mainScreenButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMainScreenSelected();
            }
        });

        return view;
    }
}
