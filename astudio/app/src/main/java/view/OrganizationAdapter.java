package view;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.astudio.R;
import java.util.ArrayList;

import model.Organization;

public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.MyViewHolder> {

    // used to inflate layout
    Context context;

    // holds models
    ArrayList<Organization> organizations;

    // constructor to get values for variables
    public OrganizationAdapter(Context context, ArrayList<Organization> organizations){
        this.context = context;
        this.organizations= organizations;

    }

    @NonNull
    @Override
    // inlfating layout and giving look to each row
    public OrganizationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       LayoutInflater inflater = LayoutInflater.from(context);
       View view = inflater.inflate(R.layout.organization_view, parent, false);
       return new OrganizationAdapter.MyViewHolder(view);
    }

    // assign values to each rows as they come back on the screen; dependent on position of recycler view
    @Override
    public void onBindViewHolder(@NonNull OrganizationAdapter.MyViewHolder holder, int position) {
        holder.orgName.setText(organizations.get(position).getOrganizationName());
    }

    // wants to know how many items in total
    @Override
    public int getItemCount() {
        return organizations.size();
    }

    // inner class; similar to oncreate method
    // grabbing views from organization view row layout file
    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView orgName;

        public MyViewHolder(@NonNull View textView) {
            super(textView);

            orgName = textView.findViewById(R.id.eventOrgName);

        }
    }
}