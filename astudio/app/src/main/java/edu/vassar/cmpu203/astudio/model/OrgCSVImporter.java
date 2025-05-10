package edu.vassar.cmpu203.astudio.model;

import android.content.Context;
import edu.vassar.cmpu203.astudio.R;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import com.opencsv.CSVReader;

/**
 * A utility class for importing organizations from a CSV file
 * into the {@link OrgDatabase}.
 */
public class OrgCSVImporter {

    /**
     * Imports organization data from a CSV file located in the app's raw resources.
     * Each row in the CSV is expected to contain three columns:
     * organization name, description, and pin (as an integer).
     * The first line is treated as a header and skipped.
     *
     * @param context The application context used to access resources.
     */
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

            String orgName = line[0].trim();
            String orgDescription = line[1].trim();
            String pinString = line[2].trim();

            int pin;
            try {
                pin = Integer.parseInt(pinString);
            } catch (NumberFormatException e) {
                pin = -1;  // Invalid or missing pin
            }

            Organization org = new Organization(orgName);
            org.setOrgDescription(orgDescription);
            org.setPin(pin);
            OrgDatabase.addOrganization(org);
        }
    }
}
