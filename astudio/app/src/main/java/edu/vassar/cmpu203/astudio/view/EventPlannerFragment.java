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
    private Button mainScreenButton;  // Reference to the "Main Screen" button
    private Listener listener;


    public interface Listener {
        void onCreateEventSelected();
        void onMainScreenSelected();  // Interface method to go back to the WelcomeFragment
    }


    public void setListener(Listener listener) {
        this.listener = listener;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event_planner, container, false);


        createEventButton = view.findViewById(R.id.button);
        mainScreenButton = view.findViewById(R.id.mainScreenButton);  // Find the "Main Screen" button by its ID


        createEventButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCreateEventSelected();
            }
        });


        // Set the listener for the "Main Screen" button to navigate back to the WelcomeFragment
        mainScreenButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMainScreenSelected();  // Notify the listener to switch back to the WelcomeFragment
            }
        });


        return view;
    }
}

