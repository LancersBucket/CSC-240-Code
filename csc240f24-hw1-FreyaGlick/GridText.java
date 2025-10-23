// Freya Glick
import java.util.ArrayList;
import java.util.Scanner;

public class GridText {
    protected ArrayList<String> gridText = new ArrayList<String>();

    public GridText(String source, String delimieter) {
        String[] splt = source.split(delimieter, 0);
        for (int i = 0; i < splt.length; i++) {
            gridText.add(splt[i]);
        }
    }
    public GridText(Scanner source, int numLines) {
        for (int i = 0; i < numLines; i++) {
            if (source.hasNextLine()) {
                gridText.add(source.nextLine());
            }
        }
    }
    
    public int numRows() {
        return gridText.size();
    }
    public int length(int row) { 
        if (row < numRows()) {
            return gridText.get(row).length();
        }
        return 0;
    }
    public Character at(int row, int col) {
        if ((row < 0 || row > numRows() - 1) || (col < 0 || col > length(row) - 1)) {
            return null;
        }
        return gridText.get(row).charAt(col);
    }
}
