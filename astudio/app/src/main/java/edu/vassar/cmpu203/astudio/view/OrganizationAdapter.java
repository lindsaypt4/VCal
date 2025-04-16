package edu.vassar.cmpu203.astudio.view;
import static android.os.Build.VERSION_CODES.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import edu.vassar.cmpu203.astudio.model.Organization;
import java.util.ArrayList;

public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.MyViewHolder> {

    // Used to inflate layout
    private Context context;

    // Holds models
    private ArrayList<Organization> organizations;

    // Constructor to get values for variables
    public OrganizationAdapter(Context context, ArrayList<Organization> organizations) {
        this.context = context;
        this.organizations = organizations;
    }

    @NonNull
    @Override
    // Inflating layout and giving look to each row
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R, parent, false);
        return new MyViewHolder(view);
    }

    // Assign values to each row as they come back on the screen; dependent on position of recycler view
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.orgName.setText(organizations.get(position).getOrganizationName());
    }

    // Wants to know how many items in total
    @Override
    public int getItemCount() {
        return organizations.size();
    }

    // Inner class to bind views from organization_view.xml
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView orgName;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            orgName = itemView.findViewById(R);  // Ensure this ID exists in the XML
        }
    }
    public void updateList(List<Organization> newList) {
        this.organizationList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }
}
