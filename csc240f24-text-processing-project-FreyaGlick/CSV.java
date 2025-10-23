import java.io.*;

public class CSV {
    private String fileName;
    private String data;
    
    public CSV(String fileName, DataSet data) {
        this.fileName = fileName;
        this.data = data.toString();
    }

    public boolean writeFile() {
        try {
            FileWriter f = new FileWriter(fileName+".csv");
            f.write(data);
            f.close();
            return true;
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            return false;
        }
    }
}
