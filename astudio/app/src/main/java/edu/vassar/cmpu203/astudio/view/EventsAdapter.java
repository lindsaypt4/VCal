package edu.vassar.cmpu203.astudio.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.model.Event;

import java.util.ArrayList;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.MyViewHolder> {

    // used to inflate layout
    Context context;
    // holds models
    ArrayList<Event> events;

    // constructor to get values for variables
    public EventsAdapter(Context context, ArrayList<Event> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    // inflating layout and giving look to each row
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.event_view, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    // assign values to each row as they come back on the screen; dependent on position of recycler view
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Event event = events.get(position);
        holder.org.setText(event.getOrgName());
        holder.eventTitle.setText(event.getEventTitle());
        holder.location.setText(event.getLocation());
        holder.date.setText(event.getDate());
        holder.time.setText(event.getTime());
    }

    // wants to know how many items in total
    @Override
    public int getItemCount() {
        return events.size();
    }

    // inner class; similar to onCreate method
    // grabbing views from event view row layout file
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView org, eventTitle, location, date, time;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            org = itemView.findViewById(R.id.eventOrgName);
            eventTitle = itemView.findViewById(R.id.eventTitle);
            location = itemView.findViewById(R.id.eventLocation);
            date = itemView.findViewById(R.id.eventDate);
            time = itemView.findViewById(R.id.eventTime);
        }
    }
}
