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

public class OrganizationDescriptionFragment extends Fragment {

    private FragmentOrgDescriptionBinding binding;
    private Listener listener;
    private Organization organization;

    // Interface for communication with ControllerActivity
    public interface Listener {
        void onReturnToFindOrganization();  // Update method to match ControllerActivity
    }

    // Static factory method to create a new instance of OrgDescription
    public static OrganizationDescriptionFragment newInstance(String organizationName, String organizationDescription) {
        OrganizationDescriptionFragment fragment = new OrganizationDescriptionFragment();
        Bundle args = new Bundle();
        args.putString("org_name", organizationName);
        args.putString("org_description", organizationDescription);
        fragment.setArguments(args);
        return fragment;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentOrgDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String organizationName = getArguments().getString("org_name", "");
            String organizationDescription = getArguments().getString("org_description", "");
            this.organization = OrgDatabase.getOrganization(organizationName); // Fetch the organization object

            binding.organizationName.setText(organizationName);
            binding.organizationDescription.setText(organizationDescription);

            // Set the initial state of the switch based on the subscription status
            binding.switch1.setChecked(organization.isSubscribed());

            // Toggle the subscription status when the switch is clicked
            binding.switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                organization.setSubscribed(isChecked);
                if (isChecked) {
                    OrgDatabase.addSubscribedOrg(organization); // Add to subscribed list
                } else {
                    OrgDatabase.removeSubscribedOrg(organization); // Remove from subscribed list
                }
            });
        }

        binding.backButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReturnToFindOrganization();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Clean up binding to avoid memory leaks
    }
}
