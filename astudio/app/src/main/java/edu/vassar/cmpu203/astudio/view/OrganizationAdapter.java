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
    private final Listener listener;

    // Define Listener interface for interaction with the Fragment/Activity
    public interface Listener {
        void onOrganizationClicked(Organization organization);
    }

    // Constructor to initialize listener
    public OrganizationAdapter(Listener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrganizationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the individual item layout (organization_item.xml)
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.organization_item, parent, false);
        return new OrganizationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrganizationViewHolder holder, int position) {
        final Organization org = organizationList.get(position);
        holder.orgName.setText(org.getName());

        // Set up click listener for each organization item
        holder.itemView.setOnClickListener(v -> {
            // Call listener when an organization item is clicked
            if (listener != null) {
                listener.onOrganizationClicked(org);
            }
        });
    }

    @Override
    public int getItemCount() {
        return organizationList != null ? organizationList.size() : 0;
    }

    // Update the list of organizations and notify adapter of the change
    public void setOrganizations(List<Organization> organizations) {
        this.organizationList = organizations;
        notifyDataSetChanged();
    }

    // ViewHolder class to bind data to views
    static class OrganizationViewHolder extends RecyclerView.ViewHolder {
        final TextView orgName;

        public OrganizationViewHolder(@NonNull View itemView) {
            super(itemView);
            orgName = itemView.findViewById(R.id.org_name);  // Assuming org_name is in organization_item.xml
        }
    }
}
