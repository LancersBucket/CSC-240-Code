package tabular;
import java.util.ArrayList;
import java.util.Random;

/**
 * Author: Freya Glick
 * Date: 9/30/24
 * Purpose: The Linear Regression Model
 */
public class LinearModel extends Model {
    private double[] coeff;
    private double intercept;
    private double changeRate;

    /**
     * @param rate - the update/learning rate
     * @param training - the training data
     */
    public LinearModel(double rate, DataSet training) {
        super(training);
        changeRate = rate;
        initCoefficients();
        for (int i = 0; i < 1000; i++) {
            updateCoeff();
        }
    }
    
    /**
     * helper function to initialize coeff and intercept
     */
    private void initCoefficients() {
        // instantiate an array of size n for coeff, where n is
        // the number of independent variables in the training data
        coeff = new double[trainingData.getNumIndependentVariables()];

        // initialize each value in coeff to be a random double 
        // between -0.0001 and 0.0001
        Random rand = new Random();
        for (int i = 0; i < coeff.length; i++) {
            double randomNum = -0.0001 + (0.0001 + 0.0001) * rand.nextDouble();
            coeff[i] = randomNum;
        }

        intercept = -0.0001 + (0.0001 + 0.0001) * rand.nextDouble();
    }

    /**
     * This makes a prediction based on the current 
     * coefficients and intercept
     * @param x
     * @return
     */
    public double predict(double[] x) {
        // (coef[0] * x[0]) + ... + (coef[n] * x[n]) + intercept
        double total = intercept;
        for (int i = 0; i < x.length; i++) {
            total += (coeff[i]*x[i]);
        }
        return total;
    }

    /**
     * helper function that does one iteration of computing 
     * the error and updating the coefficients and the intercept
     */
    private void updateCoeff() {
        // get the predictions for each row by calling predict()
        double[] pred = predict();

        // get the data rows
        ArrayList<DataRow> rows = trainingData.getRows();

        // for each coefficient 
        // compute the sum of the error times the variable
        // then multiply by 2 and divide by the number of predictions
        for(int i = 0; i < coeff.length; ++i) {
            double sum = 0;
            for(int j = 0; j < pred.length; ++j) {
                DataRow row = rows.get(j);
                double x_i = row.getIndependentVariables()[i];
                sum += (pred[j] - row.getDependentVariable()) * x_i;
            }
            coeff[i] = coeff[i] - changeRate * sum * 2.0 / pred.length;
        }

        // for the intercept 
        double sum = 0;
        for(int j = 0; j < pred.length; ++j) {
            DataRow row = rows.get(j);
            sum += pred[j] - row.getDependentVariable();
        }
        intercept = intercept - changeRate * sum * 2.0 / pred.length;
    }

    /**
     * Written format of the LinearModel
     */
    public String toString() {
        String result = "";
        for (int i = 0; i < coeff.length; i++) {
            result += String.valueOf(coeff[i]) + "*X" + i + " + ";
        }
        result += String.valueOf(intercept);
        
        return result;
    }
}
