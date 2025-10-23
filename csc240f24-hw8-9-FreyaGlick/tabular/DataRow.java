package tabular;

/**
 * Author: Freya Glick
 * Date: 9/30/24
 * Purpose: Rows of data for the DataSet class
 */

public class DataRow {
    private double y;
    private double[] x;

    /**
     * @param y the dependent variable
     * @param x the array of independent variables
     */
    public DataRow(double y, double[] x)
    {
        this.y = y;
        this.x = x;
    }

    /**
     * @return the dependent variable
     */
    public double getDependentVariable() {
        return y;
    }

    /**
     * @return the array of independent variables
     */
    public double[] getIndependentVariables() {
        return x;
    }
}
