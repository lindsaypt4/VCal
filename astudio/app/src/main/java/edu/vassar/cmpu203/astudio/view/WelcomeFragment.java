package edu.vassar.cmpu203.astudio.view;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


import androidx.fragment.app.Fragment;


import edu.vassar.cmpu203.astudio.R;


public class WelcomeFragment extends Fragment {


    private Button studentButton;
    private Button eventPlannerButton;
    private Listener listener;


    public interface Listener {
        void onStudentSelected();
        void onEventPlannerSelected();
    }


    public void setListener(Listener listener) {
        this.listener = listener;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_welcome, container, false);

        // Display 2 buttons: Student and Event Planner
        studentButton = view.findViewById(R.id.button2);
        eventPlannerButton = view.findViewById(R.id.button3);

        // Set listeners for buttons
        studentButton.setOnClickListener(v -> {
            if (listener != null) listener.onStudentSelected();
        });


        eventPlannerButton.setOnClickListener(v -> {
            if (listener != null) listener.onEventPlannerSelected();
        });


        return view;
    }
}

