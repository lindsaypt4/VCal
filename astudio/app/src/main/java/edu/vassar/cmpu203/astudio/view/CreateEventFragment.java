package edu.vassar.cmpu203.astudio.view;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentCreateEventBinding;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

/**
 * A Fragment that allows an event planner to create a new event by
 * selecting a title, description, location, date, and time.
 */
public class CreateEventFragment extends Fragment implements CreateEventUI {

    private FragmentCreateEventBinding binding;
    private Listener listener;
    private LocalDate selectedDate;
    private LocalTime selectedTime;
    private String orgName;
    private int orgPin;

    /**
     * Creates a new instance of CreateEventFragment with the given organization name and PIN.
     *
     * @param orgName The name of the organization.
     * @param orgPin  The PIN associated with the organization.
     * @return A new instance of CreateEventFragment with bundled arguments.
     */
    public static CreateEventFragment newInstance(String orgName, int orgPin) {
        CreateEventFragment fragment = new CreateEventFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);
        args.putInt("org_pin", orgPin);
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * Sets the listener for this fragment.
     *
     * @param listener The listener to be notified of user actions.
     */
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /**
     * onCreateView() overrides method of the same name from superclass. It's purpose is to
     * inflate the xml layout associated with the fragment.
     *
     * @param inflater object to use to inflate the xml layout (create actual graphical widgets out of the xml declarations)
     * @param container where the graphical widgets will be placed
     * @param savedInstanceState any saved state information to be restored (null if none exists)
     * @return the root of the layout that has just been inflated
     */

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * onViewCreated() overrides method of the same name from superclass. It is called by the
     * android platform after the layout has been inflated, and before the view transitions to the
     * created state.
     *
     * @param view the layout's root view
     * @param savedInstanceState any saved state information to be restored (null if none exists)
     */

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            orgName = getArguments().getString("org_name");
            orgPin = getArguments().getInt("org_pin");
        }

        binding.orgName.setText(orgName);
        binding.orgName.setEnabled(false);

        binding.time.setOnClickListener(v -> openTimePickerDialog());
        binding.day.setOnClickListener(v -> openDatePickerDialog());
        binding.submitButton.setOnClickListener(v -> handleSubmit());
        binding.cancelButton.setOnClickListener(v -> handleCancel());
    }

    /**
     * Opens a time picker dialog for the user to select a time.
     */
    private void openTimePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                requireContext(),
                (view, hourOfDay, minute1) -> {
                    selectedTime = LocalTime.of(hourOfDay, minute1);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a");
                    binding.time.setText(selectedTime.format(formatter));
                },
                hour, minute, false
        );

        timePickerDialog.show();
    }

    /**
     * Opens a date picker dialog for the user to select a date.
     */
    private void openDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                (view, year1, month1, dayOfMonth) -> {
                    selectedDate = LocalDate.of(year1, month1 + 1, dayOfMonth);
                    binding.day.setText(selectedDate.format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));
                    binding.day.setTag(selectedDate.format(DateTimeFormatter.ofPattern("MMMM d yyyy")));
                },
                year, month, day);

        datePickerDialog.show();
    }

    /**
     * Handles the information that the user submits for creating an event
     * Validates date and time, then notifies the listener with the event data.
     */
    private void handleSubmit() {
        String eventTitle = binding.eventTitle.getText().toString();
        String description = binding.description.getText().toString();
        String location = binding.location.getText().toString();
        String dateStr = (String) binding.day.getTag();
        String timeStr = binding.time.getText().toString();

        try {
            if (dateStr == null || timeStr.isEmpty()) {
                throw new IllegalArgumentException();
            }

            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("MMMM d yyyy"));
            LocalTime time = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("h:mm a"));

            if (listener != null) {
                listener.onAddDetails(orgName, orgPin, eventTitle, description, location, date, time);
                listener.onSubmitCreateEvent();
            }

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Please enter a valid date and time.", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Handles when the user cancels event creation.
     * Notifies the listener to revert to the previous screen (EventPlannerFragment)
     */
    private void handleCancel() {
        if (listener != null) {
            listener.onCancelCreateEvent();
        }
    }
}
