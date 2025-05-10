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

<<<<<<< HEAD
public class EditEventFragment extends Fragment {
=======
/**
 * A Fragment that allows users to edit or delete an existing event.
 * Provides functionality for modifying event fields such as title,
 * description, location, date, and time.
 */
public class EditEventFragment extends Fragment implements EditEventUI {
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3

    private FragmentEditEventBinding binding;
    private EditEventUI.Listener listener;
    private Event originalEvent;
    private LocalDate selectedDate;
    private LocalTime selectedTime;

<<<<<<< HEAD
=======
    /**
     * Sets the listener that handles actions triggered by this fragment.
     *
     * @param listener The EditEventUI.Listener to notify.
     */
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /**
     * Creates a new instance of EditEventFragment with the given event.
     *
     * @param event The event to edit.
     * @return A new instance of EditEventFragment.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    public static EditEventFragment newInstance(Event event) {
        EditEventFragment fragment = new EditEventFragment();
        Bundle args = new Bundle();
        args.putSerializable("event", event);
        fragment.setArguments(args);
        return fragment;
    }

<<<<<<< HEAD
    public void setListener(EditEventUI.Listener listener) {
        this.listener = listener;
    }

    @Nullable
=======
    /**
     * Called to inflate the fragment's UI.
     *
     * @param inflater           The LayoutInflater object to inflate views.
     * @param container          The parent view the fragment UI should attach to.
     * @param savedInstanceState If non-null, fragment is being re-created.
     * @return The root view of the fragment.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentEditEventBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Called once the view has been created. Initializes the form fields
     * and sets up listeners for buttons and input fields.
     *
     * @param view               The root view of the fragment.
     * @param savedInstanceState If non-null, fragment is being re-created.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            originalEvent = (Event) getArguments().getSerializable("event");
<<<<<<< HEAD
            populateFields();
=======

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
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
        }

        setListeners();
    }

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

    private void setListeners() {
        binding.day.setOnClickListener(v -> openDatePickerDialog());
        binding.time.setOnClickListener(v -> openTimePickerDialog());
        binding.submitButton.setOnClickListener(v -> handleSubmitEdit());
        binding.cancelButton.setOnClickListener(v -> handleCancelEdit());
        binding.deleteEventButton.setOnClickListener(v -> handleDelete());
    }

    /**
     * Opens a date picker dialog for editing the event date.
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
     * Opens a time picker dialog for editing the event time.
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
     * Handles the form submission for editing an event.
     * Updates the original event and notifies the listener.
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
     * Handles canceling the edit operation and notifies the listener.
     */
    private void handleCancelEdit() {
        if (listener != null) {
            listener.onCancelEditEvent();
        }
    }

    /**
     * Handles deletion of the event and notifies the listener.
     */
    private void handleDelete() {
        if (listener != null) {
            listener.onDeleteEvent(originalEvent);
        }
    }
}
