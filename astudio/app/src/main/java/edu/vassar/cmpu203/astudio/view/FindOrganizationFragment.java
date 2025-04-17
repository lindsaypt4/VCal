package edu.vassar.cmpu203.astudio.view;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.astudio.databinding.FragmentFindOrganizationBinding;
import edu.vassar.cmpu203.astudio.model.Organization;
import edu.vassar.cmpu203.astudio.model.OrgDatabase;
import java.util.ArrayList;

public class FindOrganizationFragment extends Fragment implements FindOrganization {
    private FragmentFindOrganizationBinding binding;
    private FindOrganization.Listener listener;
    private OrganizationAdapter organizationAdapter;
    private ArrayList<Organization> organizations = new ArrayList<>();
    private ArrayList<Organization> allOrganizations = new ArrayList<>();
    private ArrayList<Organization> subscribedOrganizations = new ArrayList<>();
    private ArrayList<Organization> displayedOrganizations = new ArrayList<>();

    public FindOrganizationFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        this.binding = FragmentFindOrganizationBinding.inflate(inflater, container, false);

        // Initialize the organizations list
        ArrayList<Organization> orgList = OrgDatabase.getSampleOrganizations();

        // Set up the RecyclerView and adapter, passing Context and organizations list to the adapter constructor
        organizationAdapter = new OrganizationAdapter(getContext(), orgList);
        RecyclerView recyclerView = binding.AllOrgsRecView;
        recyclerView.setAdapter(organizationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        return binding.getRoot();
    }

    private void onClickSubscribe (){
        // notify listener -> pass to controller
        // any interaction from user to back end, want controller to do that
        listener.showSubscribedOrgs();
    }

    @Override
    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
