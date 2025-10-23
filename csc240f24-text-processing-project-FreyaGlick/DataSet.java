import java.util.ArrayList;
import java.util.Arrays;

public class DataSet {
    private String[] headers;
    private ArrayList<String[]> data = new ArrayList<String[]>();

    public DataSet(String[] head) {
        headers = head;
    }

    public void addRow(String[] in) {
        data.add(in);
    }

    public String[] getRow(int index) {
        return data.get(index);
    }

    public int findRow(String toFind, int headerPos) {
        // Finds a string given a column
        for (int i = 0; i < data.size(); i++) {
            if (getRow(i)[headerPos].equals(toFind)) {
                return i;
            }
        }
        return -1;
    }

    public String getItem(int col, int row) {
        return getRow(row)[col];
    }

    public void setItem(int col, int row, String set) {
        data.get(row)[col] = set;
    }

    public int countHeaders() {
        return headers.length;
    }
    
    public String[] getHeaders() {
        return headers;
    }

    public int headerToPos(String header) {
        // Converts a header name to it's position in the DataSet
        for (int i = 0; i < headers.length; i++) {
            if (headers[i] == header) {
                return i;
            }
        }
        return -1;
    }

    public DataSet summarizeData(String category) {
        // Creates a total count of a given column in the DataSet
        String[] head = {category,"Count"};
        DataSet sum = new DataSet(head);
        int catPos = headerToPos(category);

        // Loop over each element in the main DataSet
        // If there is already an entry in the table, increment the number in count
        // Otherwise add a new entry to the table
        boolean found = false;
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < sum.size(); j++) {
                if (getItem(catPos, i).equals(sum.getItem(0, j))) {
                    sum.setItem(1, j, String.valueOf(Integer.valueOf(sum.getItem(1, j)) + 1));
                    found = true;
                    break;
                }
            }

            if (!found) {
                String[] tmp = {getItem(catPos, i),"1"};
                sum.addRow(tmp);
            } else {
                found = false;
            }
        }
        return sum;
    }

    public int size() {
        return data.size();
    }

    public void sort(String head) {
        // Sort the data given a specific column
        int col = headerToPos(head);
        ArrayList<String[]> toSort = new ArrayList<String[]>(data);
        ArrayList<String[]> sorted = new ArrayList<String[]>();
        
        while (toSort.size() > 0) {
            int smallPos = 0;
            for (int i = 0; i < toSort.size(); i++) {
                if (toSort.get(smallPos)[col].compareTo(toSort.get(i)[col]) < 0) {
                    smallPos = i;
                }
            }
            sorted.add(0,toSort.get(smallPos));
            toSort.remove(smallPos);
        }

        data = sorted;
    }

    public void sort(String head, boolean reverse) {
        // Sort the data given a specific column, but can also reverse the sorting 
        int col = headerToPos(head);
        ArrayList<String[]> toSort = new ArrayList<String[]>(data);
        ArrayList<String[]> sorted = new ArrayList<String[]>();
        
        while (toSort.size() > 0) {
            int smallPos = 0;
            for (int i = 0; i < toSort.size(); i++) {
                if (toSort.get(smallPos)[col].compareTo(toSort.get(i)[col]) < 0) {
                    smallPos = i;
                }
            }
            if (reverse) {
                sorted.add(toSort.get(smallPos));
            }
            else {
                sorted.add(0,toSort.get(smallPos));
            }
            toSort.remove(smallPos);
        }

        data = sorted;
    }

    public void sortDate() {
        // Sorts specifcially the date
        // This was needed because the dates contained both a month and the day
        int col = headerToPos("Date");
        ArrayList<String[]> toSort = new ArrayList<String[]>(data);
        ArrayList<String[]> sorted = new ArrayList<String[]>();
        
        while (toSort.size() > 0) {
            int smallPos = 0;
            for (int i = 0; i < toSort.size(); i++) {
                if (dateCompare(toSort.get(smallPos)[col],toSort.get(i)[col]) < 0) {
                    smallPos = i;
                }
            }
            sorted.add(0,toSort.get(smallPos));
            toSort.remove(smallPos);
        }

        data = sorted;
    }

    public int dateCompare(String d1, String d2) {
        // Compares the dates first by month then by day
        ArrayList<String> month = new ArrayList<String>(Arrays.asList("jan","feb","mar","april","may","june",
        "july","aug","sept","oct","nov","dec"));

        String month1;
        String month2;
        try {
            month1 = d1.split("( |[0-9]|\\.)")[0];
        } catch (Exception e) {
            return -1;
        }
        try {
            month2 = d2.split("( |[0-9]|\\.)")[0];
        } catch (Exception e) {
            return 1;
        }

        int i1 = month.indexOf(month1);
        int day1 = Integer.valueOf(d1.split("[^0-9]+")[1]);
        
        int i2 = month.indexOf(month2);
        int day2 = Integer.valueOf(d2.split("[^0-9]+")[1]);
        
        if (i1 < i2) {
            return -1;
        }
        else if (i1 == i2) {
            if (day1 < day2) {
                return -1;
            }
            else if (day1 == day2) {
                return 0;
            }
            else {
                return 1;
            }
        }
        else {
            return 1;
        }
    }

    public String toString() {
        // Displays the DataSet as a CSV
        String result = "";
        for (int head = 0; head < headers.length; head++) {
            result += headers[head] + ",";
        }
        // Remove last comma
        result = result.substring(0, result.length() - 1);

        result += "\n";

        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).length; j++) {
                result += data.get(i)[j] + ",";
            }
            // Remove last comma
            result = result.substring(0, result.length() - 1);
            result += "\n";
        }
        return result;
    }
}
