package edu.vassar.cmpu203.astudio.model;

import android.content.Context;
import edu.vassar.cmpu203.astudio.R;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import com.opencsv.CSVReader;

public class OrgCSVImporter {

    public static void importFromCSV(Context context) {
        InputStream is = context.getResources().openRawResource(R.raw.orgs);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        CSVReader csvReader = new CSVReader(reader);

        String[] line;
        boolean isFirstLine = true;

        while (true) {
            try {
                line = csvReader.readNext();
                if (line == null) break;
            } catch (Exception e) {
                break;
            }

            if (isFirstLine) {
                isFirstLine = false; // Skip the header line
                continue;
            }

            if (line.length < 3) continue;

            String orgName = line[0].trim();  // Organization name
            String orgDescription = line[1].trim();  // Organization description
            String pinString = line[2].trim();  // Pin, as a String first

            // Convert the pin to an integer (assuming it's a valid number)
            int pin;
            try {
                pin = Integer.parseInt(pinString);
            } catch (NumberFormatException e) {
                pin = -1;  // Handle the case where the pin is invalid, set a default or error value
            }

            // Create the organization and add it to the database
            Organization org = new Organization(orgName);
            org.setOrgDescription(orgDescription);
            org.setPin(pin);  // Pass the pin as an integer
            OrgDatabase.addOrganization(org);
        }
    }
}
