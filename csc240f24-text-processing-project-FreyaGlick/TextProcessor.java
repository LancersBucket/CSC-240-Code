import java.io.*;
import java.util.*;
import java.util.regex.*;

public class TextProcessor {
    String filename;
    String start;
    String end;
    DataSet data;

    public TextProcessor(String filename, String start, String end) {
        this.filename = filename;
        this.start = start;
        this.end = end;
    }

    public DataSet processList() {
        // Create a new DataSet with the provided headers
        String[] headers = {"Crime", "Date", "Name", "City", "State"};
        DataSet extractedData = new DataSet(headers);

        StringBuilder data = new StringBuilder();
        // Read in the file
        try {
            File myObj = new File(filename);
            Scanner myReader = new Scanner(myObj);
            boolean read = false;
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                
                // Stop reading if it sees the end line
                if (line.equals(end)) {
                    read = false;
                }
                // Read in the line and appen a newline
                if (read) {
                    data.append(line);
                    data.append("\n");
                }
                // Start reading if it sees the start line
                if (line.equals(start)) {
                    read = true;
                }
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        // Uses RegEx and several splits to eventually arrive at only the crimes and entires
        String rex = "\\n[A-Z]+\\n";
        Matcher m = Pattern.compile(rex).matcher(data.toString());
        m.find();
        String firstEntry = m.group().trim();
        String[] npentries = (firstEntry + "\n\n" + data.toString().split(rex,2)[1].trim()).split("\n\n\n");

        // Loop over each crime and entry
        for (int i = 0; i < npentries.length; i++) {
            String[] crimesAndEntries = npentries[i].split("\n\n");
            
            // Pull the name out
            String crime = crimesAndEntries[0];

            // Get a list of all the entires by ';'
            String[] crimeEntries = crimesAndEntries[1].replace("\n","").trim().split(";");
            
            // Loop over list of entries
            for (int j = 0; j < crimeEntries.length; j++) {
                String[] entryData = new String[extractedData.countHeaders()];
                
                // Add the crime name as the first element in the list
                entryData[0] = crime.toLowerCase();

                // Get the other data from the array
                String[] other = crimeEntries[j].split(",");

                // Manual correction for entry with a ',' instead of ';'
                if (other.length == 8) {
                    entryData[1] = other[0].trim().toLowerCase();
                    entryData[2] = other[1].trim().toLowerCase();
                    entryData[3] = other[2].trim().toLowerCase();
                    entryData[4] = correctState(other[3].trim().toLowerCase());
                    extractedData.addRow(entryData);
                    
                    String[] entryData2 = new String[extractedData.countHeaders()];
                    entryData2[0] = crime.toLowerCase();
                    entryData2[1] = other[4].trim().toLowerCase();
                    entryData2[2] = other[5].trim().toLowerCase();
                    entryData2[3] = other[6].trim().toLowerCase();
                    entryData2[4] = correctState(other[7].trim().toLowerCase());
                    extractedData.addRow(entryData2);
                    continue;
                }
                else if (other.length == 5) {
                    // Weird edge case with two entries having a name and then 'or [name]' listed.
                    // [ Feb. 26,  Joseph Hayne,  or Paine,  Jellico,  Tenn.]
                    // [ May 10,  Haywood Banks,  or Marksdale,  Columbia,  S.C.]
                    entryData[1] = other[0].trim().toLowerCase();
                    entryData[2] = other[1].trim().toLowerCase() + " " + other[2].trim().toLowerCase();
                    entryData[3] = other[3].trim().toLowerCase();
                    entryData[4] = correctState(other[4].trim().toLowerCase());
                    extractedData.addRow(entryData);
                    continue;
                }
                else if (other.length == 3) {
                    // Manual correction for entry with only three points
                    entryData[1] = other[0].trim().toLowerCase();
                    entryData[2] = other[1].trim().toLowerCase();
                    entryData[3] = "unknown";
                    entryData[4] = correctState(other[2].trim().toLowerCase());
                    extractedData.addRow(entryData);
                    continue;
                }
                
                for (int k = 0; k < other.length; k++) {
                    // Fix the formatting of the state entry
                    if (k == 3) {
                        entryData[4] = correctState(other[3].trim().toLowerCase());
                        continue;
                    }
                    // Loop over each element and add it to the list
                    entryData[k+1] = other[k].trim().toLowerCase();
                }
                // Add the file datalist to the DataSet
                extractedData.addRow(entryData);
            }
        }
        this.data = extractedData;
        return extractedData;
    }

    public DataSet processSummary(String category) {
        // Processes just the summary tables

        // Create a new DataSet with the provided headers
        String[] headers = {category, "Count"};
        DataSet extractedData = new DataSet(headers);

        StringBuilder data = new StringBuilder();
        // Read in the file
        try {
            File myObj = new File(filename);
            Scanner myReader = new Scanner(myObj);
            boolean read = false;
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                
                // Stop reading if it sees the end line
                if (line.equals(end)) {
                    read = false;
                }
                // Read in the line and appen a newline
                if (read) {
                    data.append(line);
                    data.append("\n");
                }
                // Start reading if it sees the start line
                if (line.equals(start)) {
                    read = true;
                }
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        String npentries = data.toString().replace("\n","").replace(".", "");

        // Get a list of all the entires by ';'
        String[] crimeEntries = npentries.split(";");
        
        // Loop over list of entries
        for (int j = 0; j < crimeEntries.length; j++) {
            String[] entryData = new String[extractedData.countHeaders()];

            // Get the other data from the array
            String[] other = crimeEntries[j].split(",");

            // If the length is three, manually reconfigure the output row
            if (other.length == 3) {
                entryData[0] = other[0].trim().toLowerCase();
                entryData[1] = other[2].trim().toLowerCase();
                extractedData.addRow(entryData);
                continue;
            }
            // Otherwise loop over the two elements and add them to the row
            for (int k = 0; k < other.length; k++) {
                entryData[k] = other[k].trim().toLowerCase();
            }
            extractedData.addRow(entryData);
        }
        this.data = extractedData;
        return extractedData;
    }

    public String correctState(String state) {
        // Corrects state abreviations with the full names
        state = state.replace(".", "");
        switch (state.toLowerCase()) {
            case "ala":
                return "alabama";
            case "ark":
                return "arkansas";
            case "miss":
                return "mississippi";
            case "ga":
                return "georgia";
            case "la":
                return "louisiana";
            case "fla":
                return "florida";
            case "mo":
                return "missouri";
            case "ky":
                return "kentucky";
            case "sc":
                return "south carolina";
            case "va":
                return "virginia";
            case "ill":
                return "illinois";
            case "it":
                return "indian territory";
            case "ny":
                return "new york";
            case "kan":
                return "kansas";
            case "tenn":
                return "tennessee";
            case "tex":
                return "texas";
            case "west wississippi":
                return "mississippi";
            case "ind":
                return "indiana";
            case "pa":
                return "pennsylvania";
            case "w va":
                return "west virginia";
            case "west texas":
                return "texas";
            case "md":
                return "maryland";
            default:
                return state;
        }
    }
}
