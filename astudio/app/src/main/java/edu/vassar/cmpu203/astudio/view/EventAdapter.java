package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import edu.vassar.cmpu203.astudio.databinding.EventItemBinding;
import edu.vassar.cmpu203.astudio.model.Event;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    public interface OnEventClickListener {
        void onEventClick(Event event);
    }

    private final List<Event> eventList = new LinkedList<>();
    private final OnEventClickListener clickListener;

    public EventAdapter(OnEventClickListener listener) {
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        EventItemBinding binding = EventItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EventViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        holder.bind(eventList.get(position), clickListener);
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public void setEvents(@NonNull List<Event> events) {
        if (!eventList.equals(events)) {  // Check if the events list has changed
            this.eventList.clear();
            this.eventList.addAll(events);
            notifyDataSetChanged();
        }
    }

    // This method can be called to update the list from OrgDatabase
    public void updateEventsList() {
        setEvents(OrgDatabase.getAllEvents());  // Update the event list from OrgDatabase
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        private final EventItemBinding binding;

        public EventViewHolder(@NonNull EventItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Event event, OnEventClickListener listener) {
            // Safeguard against null values
            binding.eventOrgName.setText(event.getOrganization() != null ? event.getOrganization().getName() : "Unknown Organization");
            binding.eventTitle.setText(event.getTitle() != null ? event.getTitle() : "Untitled Event");
            binding.eventLocation.setText(event.getLocation() != null ? event.getLocation() : "No Location");

            String formattedDate = event.getDate() != null ? event.getDate().format(DateTimeFormatter.ofPattern("MMMM d")) : "No Date";
            String formattedTime = event.getTime() != null ? event.getTime().format(DateTimeFormatter.ofPattern("h:mm a")) : "No Time";

            binding.eventDate.setText(formattedDate);
            binding.eventTime.setText(formattedTime);

            binding.getRoot().setOnClickListener(v -> listener.onEventClick(event));
        }
    }
}
