package edu.vassar.cmpu203.astudio.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import edu.vassar.cmpu203.astudio.databinding.FragmentFindOrganizationBinding;

public class FindOrganizationFragment extends Fragment {

   private FragmentFindOrganizationBinding binding;
    private FindOrganization.Listener listener;
    private final OrganizationAdapter organizationAdapter = new OrganizationAdapter();

    public FindOrganizationFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        this.binding = FragmentFindOrganizationBinding.inflate(inflater,container,false);
        return this.binding.getRoot();
    }

}