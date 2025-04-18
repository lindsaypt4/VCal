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
        // Inflate the item layout for each organization
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.organization_item, parent, false);
        return new OrganizationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrganizationViewHolder holder, int position) {
        final Organization org = organizationList.get(position);

        // Set the organization name in the TextView
        holder.orgName.setText(org.getName());
    }

    @Override
    public int getItemCount() {
        // Return the size of the organization list
        return organizationList != null ? organizationList.size() : 0;
    }

    public void setOrganizations(List<Organization> organizations) {
        // Update the organization list and notify the adapter
        this.organizationList = organizations;
        notifyDataSetChanged();
    }

    static class OrganizationViewHolder extends RecyclerView.ViewHolder {
        final TextView orgName;

        public OrganizationViewHolder(@NonNull View itemView) {
            super(itemView);

            // Bind the TextView to show organization name
            orgName = itemView.findViewById(R.id.org_name);
        }
    }
}
