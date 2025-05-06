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

public class CreateEventFragment extends Fragment implements CreateEventUI {

    private FragmentCreateEventBinding binding;
    private Listener listener;
    private LocalDate selectedDate;
    private LocalTime selectedTime;
    private String orgName;  // Store org name
    private int orgPin;  // Store org pin

    public static CreateEventFragment newInstance(String orgName, int orgPin) {
        CreateEventFragment fragment = new CreateEventFragment();
        Bundle args = new Bundle();
        args.putString("org_name", orgName);  // Pass org name as argument
        args.putInt("org_pin", orgPin);  // Pass org pin as argument
        fragment.setArguments(args);
        return fragment;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentCreateEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Get org name and pin from arguments
        if (getArguments() != null) {
            orgName = getArguments().getString("org_name");
            orgPin = getArguments().getInt("org_pin");  // Retrieve the pin
        }

        // Set org name in the non-editable field
        binding.orgName.setText(orgName);
        binding.orgName.setEnabled(false);  // Make it non-editable

        binding.time.setOnClickListener(v -> openTimePickerDialog());
        binding.day.setOnClickListener(v -> openDatePickerDialog());
        binding.submitButton.setOnClickListener(v -> handleSubmit());
        binding.cancelButton.setOnClickListener(v -> handleCancel());
    }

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

    private void openDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                (view, year1, month1, dayOfMonth) -> {
                    selectedDate = LocalDate.of(year1, month1 + 1, dayOfMonth);

                    // Display only "April 23"
                    binding.day.setText(selectedDate.format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));

// Store full date as tag for safe parsing
                    binding.day.setTag(selectedDate.format(DateTimeFormatter.ofPattern("MMMM d yyyy")));
                },
                year, month, day);

        datePickerDialog.show();
    }

    // Inside CreateEventFragment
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

            // Pass details to listener
            if (listener != null) {
                listener.onAddDetails(orgName, orgPin, eventTitle, description, location, date, time);  // Include the orgPin
                listener.onSubmitCreateEvent();
            }

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Please enter a valid date and time.", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleCancel() {
        if (listener != null) {
            listener.onCancelCreateEvent();
        }
    }
}
