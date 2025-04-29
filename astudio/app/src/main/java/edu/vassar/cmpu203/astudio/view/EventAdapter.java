package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;
import java.util.List;

import edu.vassar.cmpu203.astudio.databinding.EventItemBinding;
import edu.vassar.cmpu203.astudio.model.Event;

import java.time.format.DateTimeFormatter;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> eventList = new LinkedList<>();

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        EventItemBinding binding = EventItemBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new EventViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        holder.bind(eventList.get(position));
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    // New method to set/update events list
    public void setEvents(@NonNull List<Event> events) {
        this.eventList = events;
        notifyDataSetChanged(); // Notify the adapter that the dataset has changed
    }

    // ViewHolder for each event item
    static class EventViewHolder extends RecyclerView.ViewHolder {

        private final EventItemBinding binding;

        public EventViewHolder(@NonNull final EventItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        // Bind data to the views
        public void bind(Event event) {
<<<<<<< HEAD
            binding.eventOrgName.setText(event.getOrganization().getName());  // Organization name
            binding.eventTitle.setText(event.getTitle());  // Event title
            binding.eventLocation.setText(event.getLocation());  // Event location

            // Format date and time
            String formattedDate = event.getDate().format(DateTimeFormatter.ofPattern("MMMM d"));  // Format date
            String formattedTime = event.getTime().format(DateTimeFormatter.ofPattern("h:mm a"));  // Format time

            binding.eventDate.setText(formattedDate);  // Set formatted date
            binding.eventTime.setText(formattedTime);  // Set formatted time
=======
            binding.eventOrgName.setText(event.getOrganization().getName());
            binding.eventTitle.setText(event.getTitle());
            binding.eventLocation.setText(event.getLocation());
            binding.eventDate.setText(event.getDate());
            binding.eventTime.setText(event.getTime());
>>>>>>> 6e4282aecf2279ede1be98979409701e12729b47
        }
    }
}
