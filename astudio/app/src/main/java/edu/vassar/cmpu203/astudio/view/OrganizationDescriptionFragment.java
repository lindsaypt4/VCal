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
    private OrganizationDescriptionUI listener;
    private Organization organization;

    public static OrganizationDescriptionFragment newInstance(String organizationName, String organizationDescription) {
        OrganizationDescriptionFragment fragment = new OrganizationDescriptionFragment();
        Bundle args = new Bundle();
        args.putString("org_name", organizationName);
        args.putString("org_description", organizationDescription);
        fragment.setArguments(args);
        return fragment;
    }

    public void setListener(OrganizationDescriptionUI listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentOrgDescriptionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String organizationName = getArguments().getString("org_name", "");
            String organizationDescription = getArguments().getString("org_description", "");
            this.organization = OrgDatabase.getOrganization(organizationName);

            binding.organizationName.setText(organizationName);
            binding.organizationDescription.setText(organizationDescription);

            binding.switch1.setChecked(organization.isSubscribed());

            binding.switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                organization.setSubscribed(isChecked);
                if (listener != null) {
                    listener.onToggleSubscription(organization, isChecked);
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
        binding = null;
    }
}
