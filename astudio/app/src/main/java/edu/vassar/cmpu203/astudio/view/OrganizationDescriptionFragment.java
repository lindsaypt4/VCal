package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentOrgDescriptionBinding;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import edu.vassar.cmpu203.astudio.model.Organization;

/**
 * Fragment that displays the name, description, and subscription status of a selected organization.
 * Allows users to subscribe or unsubscribe and return to the organization list.
 */
public class OrganizationDescriptionFragment extends Fragment {

    private FragmentOrgDescriptionBinding binding;
    private OrganizationDescriptionUI listener;
    private Organization organization;

<<<<<<< HEAD
=======
    /**
     * Listener interface for communicating back to the controller activity.
     */
    public interface Listener {
        /**
         * Called when the user navigates back to the FindOrganizationFragment.
         */
        void onReturnToFindOrganization();
    }

    /**
     * Creates a new instance of this fragment with organization details as arguments.
     *
     * @param organizationName        The name of the organization.
     * @param organizationDescription The description of the organization.
     * @return A configured instance of OrganizationDescriptionFragment.
     */
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
    public static OrganizationDescriptionFragment newInstance(String organizationName, String organizationDescription) {
        OrganizationDescriptionFragment fragment = new OrganizationDescriptionFragment();
        Bundle args = new Bundle();
        args.putString("org_name", organizationName);
        args.putString("org_description", organizationDescription);
        fragment.setArguments(args);
        return fragment;
    }

<<<<<<< HEAD
    public void setListener(OrganizationDescriptionUI listener) {
=======
    /**
     * Sets the listener to handle interactions from this fragment.
     *
     * @param listener The listener to be notified of events.
     */
    public void setListener(Listener listener) {
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
        this.listener = listener;
    }

    /**
     * Inflates the layout for this fragment.
     *
     * @param inflater           LayoutInflater used to inflate views.
     * @param container          Parent view the fragment's UI should attach to.
     * @param savedInstanceState Previously saved state.
     * @return The root view of the inflated layout.
     */
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentOrgDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Called when the view has been created. Sets up the UI and logic.
     *
     * @param view               The root view.
     * @param savedInstanceState Previously saved state.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String organizationName = getArguments().getString("org_name", "");
            String organizationDescription = getArguments().getString("org_description", "");
            this.organization = OrgDatabase.getOrganization(organizationName);

            binding.organizationName.setText(organizationName);
            binding.organizationDescription.setText(organizationDescription);

<<<<<<< HEAD
            binding.switch1.setChecked(organization.isSubscribed());

            binding.switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                organization.setSubscribed(isChecked);
                if (listener != null) {
                    listener.onToggleSubscription(organization, isChecked);
=======
            // Reflect the current subscription state in the UI
            binding.switch1.setChecked(organization.isSubscribed());

            // Update subscription state when user toggles the switch
            binding.switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                organization.setSubscribed(isChecked);
                if (isChecked) {
                    OrgDatabase.addSubscribedOrg(organization);
                } else {
                    OrgDatabase.removeSubscribedOrg(organization);
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
                }
            });
        }

        // Back button to return to the organization list
        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization();
            }
        });
    }

    /**
     * Cleans up binding to avoid memory leaks.
     */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
