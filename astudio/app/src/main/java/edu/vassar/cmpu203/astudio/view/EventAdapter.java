package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;
import java.util.List;

import edu.vassar.cmpu203.astudio.databinding.EventItemBinding;
import edu.vassar.cmpu203.astudio.model.Event;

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

    public void updateEvents(@NonNull List<Event> eventList) {
        this.eventList = eventList;
        this.notifyDataSetChanged();
    }

    public List<Event> getEventList() {
        return this.eventList;
    }


    static class EventViewHolder extends RecyclerView.ViewHolder {

        private final EventItemBinding binding;

        public EventViewHolder(@NonNull final EventItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Event event) {
            binding.eventOrgName.setText("Organization: " + event.getOrganization().getName());
            binding.eventTitle.setText(event.getTitle());
            binding.eventDescription.setText("Description: " + event.getDescription());
            binding.eventLocation.setText("Location: " + event.getLocation());
            binding.eventDate.setText("Date: " + event.getDate());
            binding.eventTime.setText("Time: " + event.getTime());
        }
    }
}
