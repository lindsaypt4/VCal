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


    // Used to inflate layout
    Context context;
    // Holds models
    ArrayList<Event> events;


    // Constructor to get values for variables
    public EventsAdapter(Context context, ArrayList<Event> events) {
        this.context = context;
        this.events = events;
    }


    @NonNull
    @Override
    // Inflating layout and giving look to each row
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        // Inflating the custom event view layout
        View view = inflater.inflate(R.layout.event_view, parent, false);
        return new MyViewHolder(view);
    }


    @Override
    // Assign values to each row as they come back on the screen; dependent on position of recycler view
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Event event = events.get(position);
        holder.eventTitle.setText(event.getEventTitle());
        holder.org.setText(event.getOrganization());
        holder.location.setText(event.getLocation());
        holder.date.setText(event.getDate());
        holder.time.setText(event.getTime());
    }


    // Wants to know how many items in total
    @Override
    public int getItemCount() {
        return events.size();
    }


    // Inner class; similar to onCreate method
    // Grabbing views from event view row layout file
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView eventTitle, org, location, date, time;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);


            // Grabbing the views from event_view.xml
            eventTitle = itemView.findViewById(R.id.eventTitle);
            org = itemView.findViewById(R.id.eventOrgName);
            location = itemView.findViewById(R.id.eventLocation);
            date = itemView.findViewById(R.id.eventDate);
            time = itemView.findViewById(R.id.eventTime);
        }
    }
}

