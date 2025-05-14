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

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

import edu.vassar.cmpu203.astudio.databinding.FragmentEditEventBinding;
import edu.vassar.cmpu203.astudio.model.Event;

/**
 * A Fragment that allows users to edit the details of an existing event.
 * Fields include event title, description, location, date, and time.
 * The organization field is displayed but not editable.
 */
public class EditEventFragment extends Fragment {

    private FragmentEditEventBinding binding;
    private EditEventUI.Listener listener;
    private Event originalEvent;
    private LocalDate selectedDate;
    private LocalTime selectedTime;

    /**
     * Creates a new instance of EditEventFragment with the specified event.
     *
     * @param event The event to be edited.
     * @return A new EditEventFragment instance with the event as an argument.
     */
    public static EditEventFragment newInstance(Event event) {
        EditEventFragment fragment = new EditEventFragment();
        Bundle args = new Bundle();
        args.putSerializable("event", event);
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * Sets the listener that will respond to user actions like update, cancel, or delete.
     *
     * @param listener An implementation of the EditEventUI.Listener interface.
     */
    public void setListener(EditEventUI.Listener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentEditEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            originalEvent = (Event) getArguments().getSerializable("event");
            populateFields();
        }

        setListeners();
    }

    /**
     * Populates the form fields with the current event's details.
     */
    private void populateFields() {
        binding.orgName.setText(originalEvent.getOrganization().getName());
        binding.orgName.setEnabled(false);
        binding.eventTitle.setText(originalEvent.getTitle());
        binding.description.setText(originalEvent.getDescription());
        binding.location.setText(originalEvent.getLocation());

        selectedDate = originalEvent.getDate();
        selectedTime = originalEvent.getTime();

        binding.day.setText(selectedDate.format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));
        binding.day.setTag(selectedDate.format(DateTimeFormatter.ofPattern("MMMM d yyyy")));
        binding.time.setText(selectedTime.format(DateTimeFormatter.ofPattern("h:mm a")));
    }

    /**
     * Attaches click listeners to date, time, submit, cancel, and delete buttons.
     */
    private void setListeners() {
        binding.day.setOnClickListener(v -> openDatePickerDialog());
        binding.time.setOnClickListener(v -> openTimePickerDialog());
        binding.submitButton.setOnClickListener(v -> handleSubmitEdit());
        binding.cancelButton.setOnClickListener(v -> handleCancelEdit());
        binding.deleteEventButton.setOnClickListener(v -> handleDelete());
    }

    /**
     * Opens a date picker dialog for the user to select a new event date.
     */
    private void openDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = selectedDate != null ? selectedDate.getYear() : calendar.get(Calendar.YEAR);
        int month = selectedDate != null ? selectedDate.getMonthValue() - 1 : calendar.get(Calendar.MONTH);
        int day = selectedDate != null ? selectedDate.getDayOfMonth() : calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (view, year1, month1, dayOfMonth) -> {
                    selectedDate = LocalDate.of(year1, month1 + 1, dayOfMonth);
                    binding.day.setText(selectedDate.format(DateTimeFormatter.ofPattern("MMMM d")));
                    binding.day.setTag(selectedDate.format(DateTimeFormatter.ofPattern("MMMM d yyyy")));
                },
                year, month, day
        );

        datePickerDialog.show();
    }

    /**
     * Opens a time picker dialog for the user to select a new event time.
     */
    private void openTimePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int hour = selectedTime != null ? selectedTime.getHour() : calendar.get(Calendar.HOUR_OF_DAY);
        int minute = selectedTime != null ? selectedTime.getMinute() : calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                requireContext(),
                (view, hourOfDay, minute1) -> {
                    selectedTime = LocalTime.of(hourOfDay, minute1);
                    binding.time.setText(selectedTime.format(DateTimeFormatter.ofPattern("h:mm a")));
                },
                hour, minute, false
        );

        timePickerDialog.show();
    }

    /**
     * Handles the submit button click by validating the input and notifying the listener.
     */
    private void handleSubmitEdit() {
        String title = binding.eventTitle.getText().toString();
        String desc = binding.description.getText().toString();
        String loc = binding.location.getText().toString();
        String dateStr = (String) binding.day.getTag();
        String timeStr = binding.time.getText().toString();

        try {
            if (dateStr == null || timeStr.isEmpty()) throw new IllegalArgumentException();

            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("MMMM d yyyy"));
            LocalTime time = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("h:mm a"));

            if (listener != null) {
                listener.onUpdateEventDetails(originalEvent, title, desc, loc, date, time);
                listener.onSubmitEditEvent();
            }

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Please enter a valid date and time.", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Handles the cancel button click by notifying the listener.
     */
    private void handleCancelEdit() {
        if (listener != null) {
            listener.onCancelEditEvent();
        }
    }

    /**
     * Handles the delete button click by notifying the listener to delete the event.
     */
    private void handleDelete() {
        if (listener != null) {
            listener.onDeleteEvent(originalEvent);
        }
    }
}
