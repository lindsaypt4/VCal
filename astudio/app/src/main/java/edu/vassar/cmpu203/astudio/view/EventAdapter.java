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

/**
 * RecyclerView Adapter for displaying a list of events.
 * Supports dynamic updates and click interaction.
 */
public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    /**
     * Interface for handling click events on an event item.
     */
    public interface OnEventClickListener {
        /**
         * Called when an event is clicked.
         *
         * @param event The clicked event.
         */
        void onEventClick(Event event);
    }

    private final List<Event> eventList = new LinkedList<>();
    private final OnEventClickListener clickListener;

    /**
     * Constructs an EventAdapter with the specified click listener.
     *
     * @param listener The listener to handle event clicks.
     */
    public EventAdapter(OnEventClickListener listener) {
        this.clickListener = listener;
    }

    /**
     * Creates a new EventViewHolder for the RecyclerView.
     *
     * @param parent   The parent ViewGroup.
     * @param viewType The view type of the new View.
     * @return A new EventViewHolder.
     */
    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        EventItemBinding binding = EventItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EventViewHolder(binding);
    }

    /**
     * Binds event data to the view at the specified position.
     *
     * @param holder   The ViewHolder to update.
     * @param position The position of the item.
     */
    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        holder.bind(eventList.get(position), clickListener);
    }

    /**
     * Returns the total number of items in the list.
     *
     * @return The number of events.
     */
    @Override
    public int getItemCount() {
        return eventList.size();
    }

    /**
     * Replaces the current list of events with a new list, and notifies the adapter.
     *
     * @param events A new list of events to display.
     */
    public void setEvents(@NonNull List<Event> events) {
        if (!eventList.equals(events)) {
            this.eventList.clear();
            this.eventList.addAll(events);
            notifyDataSetChanged();
        }
    }

<<<<<<< HEAD
=======
    /**
     * Updates the list of events from the OrgDatabase.
     */
    public void updateEventsList() {
        setEvents(OrgDatabase.getAllEvents());
    }

    /**
     * ViewHolder class that binds event data to item views.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    static class EventViewHolder extends RecyclerView.ViewHolder {
        private final EventItemBinding binding;

        /**
         * Constructs a new EventViewHolder with the specified binding.
         *
         * @param binding The view binding for the event item.
         */
        public EventViewHolder(@NonNull EventItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        /**
         * Binds the event data to the views in the layout and sets up the click listener.
         *
         * @param event    The event to display.
         * @param listener The listener to notify when the item is clicked.
         */
        public void bind(Event event, OnEventClickListener listener) {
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
