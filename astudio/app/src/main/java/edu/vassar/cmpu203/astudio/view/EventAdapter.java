package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.model.Event;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> eventList;

    public EventAdapter(List<Event> events) {
        this.eventList = events;
    }

    public void updateEvents(List<Event> updatedEvents) {
        this.eventList = updatedEvents;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.event_item, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = eventList.get(position);
        holder.org.setText("Org: " + event.getOrganization().getName());
        holder.title.setText(event.getTitle());
        holder.description.setText(event.getDescription());
        holder.location.setText("Location: " + event.getLocation());
        holder.date.setText("Date: " + event.getDate()); // Separate date
        holder.time.setText("Time: " + event.getTime()); // Separate time
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView title, org, description, location, date, time;

        public EventViewHolder(View itemView) {
            super(itemView);
            org = itemView.findViewById(R.id.eventOrgName);
            title = itemView.findViewById(R.id.eventTitle);
            description = itemView.findViewById(R.id.eventDescription);
            location = itemView.findViewById(R.id.eventLocation);
            date = itemView.findViewById(R.id.eventDate); // Separate date
            time = itemView.findViewById(R.id.eventTime); // Separate time
        }
    }
}
