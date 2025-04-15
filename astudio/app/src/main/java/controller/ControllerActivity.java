package controller;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.astudio.R;
import java.util.ArrayList;
import model.Organization;
import view.FindOrganization;
import view.OrganizationAdapter;

public class ControllerActivity extends AppCompatActivity implements FindOrganization.Listener  {

    ArrayList<Organization> organizations = new ArrayList<>();

    @Override
    public void onCreate (Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_find_organization);
        RecyclerView recyclerView = findViewById(R.id.AllOrgsRecView);
        setUpOrganizations();
        OrganizationAdapter adapter = new OrganizationAdapter(this, organizations);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
    private void setUpOrganizations() {
        String[] orgNames = getResources().getStringArray(R.array.organization_names);

        for (int i = 0; i < orgNames.length; i++) {  // Corrected the loop condition
            organizations.add(new Organization(orgNames[i]));
        }
    }
    @Override
    public void onSearchOrganization(String orgName) {
        // implement

    }
    @Override
    public void onOrgClicked(Organization organization) {
        // transition to different screen
    }
}
