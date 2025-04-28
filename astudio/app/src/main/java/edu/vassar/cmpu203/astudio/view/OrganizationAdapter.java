package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;
import java.util.List;

import edu.vassar.cmpu203.astudio.R;
import edu.vassar.cmpu203.astudio.model.Organization;

public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.OrganizationViewHolder> {

    private List<Organization> organizationList = new LinkedList<>();

    @NonNull
    @Override
    public OrganizationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the custom layout for the organization item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.organization_item, parent, false);
        return new OrganizationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrganizationViewHolder holder, int position) {
        // Get the organization for the current position
        final Organization org = organizationList.get(position);
        // Bind the organization name to the TextView
        holder.orgName.setText(org.getName());
    }

    @Override
    public int getItemCount() {
        // Return the size of the organization list
        return organizationList != null ? organizationList.size() : 0;
    }

    // Method to update the list of organizations
    public void setOrganizations(List<Organization> organizations) {
        this.organizationList = organizations;
        // Notify the adapter that the data has changed
        notifyDataSetChanged();
    }

    // ViewHolder class to hold the view for each organization item
    static class OrganizationViewHolder extends RecyclerView.ViewHolder {
        final TextView orgName;

        public OrganizationViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize the TextView for the organization name
            orgName = itemView.findViewById(R.id.org_name);
        }
    }
}
