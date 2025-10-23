import java.util.ArrayList;
import java.util.Scanner;
import tabular.DataRow;
import tabular.DataSet;
import tabular.LinearModel;


public class TestLinearModel {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        String fileName = input.nextLine();
        DataSet ds = new DataSet(fileName);
        LinearModel lm = new LinearModel(0.0001,ds);
      System.out.println("Trained Model: " + lm);
      System.out.println("Model Error: " + lm.sumSquaredError());
      ArrayList<DataRow> rows = ds.getRows();
      if(rows == null) {
          System.out.println("Data Set has no rows. stopping!");
          System.exit(10);
      }
      System.out.println("prediction, actual, error");
      for(DataRow row : rows) {
        double predict = lm.predict(row.getIndependentVariables());
        System.out.print(predict);
        System.out.print(",");
        System.out.print(row.getDependentVariable());
        System.out.print(",");
        System.out.println(predict - row.getDependentVariable());
      }
    }
}
