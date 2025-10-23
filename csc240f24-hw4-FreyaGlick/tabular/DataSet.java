package tabular;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
/**
 * Author: Freya Glick
 * Date: 9/30/24
 * Purpose: Class that holds data for the LinearModel
 */
public class DataSet {
    private ArrayList<DataRow> data = new ArrayList<DataRow>();
    private int numIndepVariables;

    /**
     * @param filename the name of the file to read the data set from
     */
    public DataSet(String filename)
    {
        // Scan in the .csv file and process the data
        try {
            Scanner reader = new Scanner(new File(filename));
            // Get the number of independent variables based on the headers of the .csv
            // Subtract 1 for the dependent var
            numIndepVariables = reader.nextLine().split(",").length - 1;
            while (reader.hasNextLine()) {
                String[] inData = reader.nextLine().split(",");
                
                // Get the independent variable from the first element
                double indep = Double.valueOf(inData[0]);
                
                // Create a new rowData array based on the independent variables
                double[] rowData = new double[numIndepVariables];
                
                // Remove the first element of inData and convert the strings to a double 
                for (int i = 1; i <= numIndepVariables; i++) {
                    rowData[i-1] = Double.valueOf(inData[i]);
                }

                // Add a new DataRow with the independent and rowData values
                data.add(new DataRow(indep, rowData));
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File Does Not Exist.");
        }
    }

    /**
     * @return the list of rows
     */
    public ArrayList<DataRow> getRows() {
        return data;
    }

    /**
     * @return the number of independent variables in each row of the data set
     */
    public int getNumIndependentVariables() {
        return numIndepVariables;
    }
}
