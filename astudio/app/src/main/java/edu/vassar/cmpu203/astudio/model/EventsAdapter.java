package edu.vassar.cmpu203.astudio.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.view.OrganizationAdapter;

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
    // inlfating layout and giving look to each row
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.event_view, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

    }

    // assign values to each rows as they come back on the screen; dependent on position of recycler view
    @Override
    public void onBindViewHolder(@NonNull OrganizationAdapter.MyViewHolder holder, int position) {
        holder.org.setText(events.get(position).getOrganization());
        holder.eventitle.setText(events.get(position).getEventTitle());
        holder.location.setText(events.get(position).getLocation());
        holder.date.setText(events.get(position).getDate());
        holder.time.setText(events.get(position).getTime());
    }

    // wants to know how many items in total
    @Override
    public int getItemCount() {
        return events.size();
    }

    // inner class; similar to oncreate method
    // grabbing views from organization view row layout file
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