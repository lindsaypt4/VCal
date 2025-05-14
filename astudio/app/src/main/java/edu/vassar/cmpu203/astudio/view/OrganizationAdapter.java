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


/**
 * RecyclerView Adapter for displaying a list of organizations.
 * Handles binding organization data to view items and user interactions.
 */
public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.OrganizationViewHolder> {

    private List<Organization> organizationList = new LinkedList<>();
    private final Listener listener;


    /**
     * Listener interface for handling click events on organization items.
     */

    public interface Listener {

        /**
         * Called when an organization item is clicked.
         *
         * @param organization The organization that was clicked.
         */
        void onOrganizationClicked(Organization organization);
    }

    /**
     * Constructor that sets the listener for item click events.
     *
     * @param listener The listener to handle click events.
     */
    public OrganizationAdapter(Listener listener) {
        this.listener = listener;
    }


    /**
     * Inflates the item layout and creates a new ViewHolder for an organization.
     *
     * @param parent   The parent ViewGroup.
     * @param viewType The type of the new view.
     * @return A new OrganizationViewHolder.
     */

    @NonNull
    @Override
    public OrganizationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.organization_item, parent, false);
        return new OrganizationViewHolder(view);
    }


    /**
     * Binds data from the organization at the given position to the ViewHolder.
     *
     * @param holder   The ViewHolder to bind data to.
     * @param position The position of the item in the dataset.
     */

    @Override
    public void onBindViewHolder(@NonNull OrganizationViewHolder holder, int position) {
        final Organization org = organizationList.get(position);
        holder.orgName.setText(org.getName());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onOrganizationClicked(org);
            }
        });
    }
    /**
     * Returns the total number of items in the data set.
     *
     * @return The number of organizations in the list.
     */

    @Override
    public int getItemCount() {
        return organizationList != null ? organizationList.size() : 0;
    }

    /**
     * Updates the dataset of organizations and refreshes the UI.
     *
     * @param organizations The new list of organizations to display.
     */
    public void setOrganizations(List<Organization> organizations) {
        this.organizationList = organizations;
        notifyDataSetChanged();
    }
    /**
     * ViewHolder class that holds the TextView for the organization name.
     */
    static class OrganizationViewHolder extends RecyclerView.ViewHolder {
        final TextView orgName;

        /**
         * Constructs a new OrganizationViewHolder.
         *
         * @param itemView The view associated with each list item.
         */
        public OrganizationViewHolder(@NonNull View itemView) {
            super(itemView);
            orgName = itemView.findViewById(R.id.org_name);  // Assuming org_name is in organization_item.xml
        }
    }
}
