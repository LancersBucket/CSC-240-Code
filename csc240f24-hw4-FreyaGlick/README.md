## CSC 240 Computer Science III

### Homework 4 - Tabular data and Linear Regression

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)


This project is to read and store a data file (such as the wine quality data set). When considering a regression or classification task, the data are often stored in csv files. These files have one dependent variable, y, which is what you are typically trying to predict, and the rest of the values are dependent variables.


### Goals

1. Practicing parsing delimited data
2. Practice composition
3. Learning more UML
4. Practice with Abstract Classes

### Getting Started

For example, suppose there is just a single *independent variable* x0.  A (very short) data file might look like this:

```
 y ,    x0
1.2 ,  1.0
4.1 ,  2.0
8.8 ,  3.0
```


Now suppose we start with a prediction 2 * x0 + 0.5.  We want to find out how close the predicted value, for each x0 value, is to the given y value in the data.  One standard way of doing this is to add up (over the rows of data) the square of the "deviation".  For this example, the result is

```
sumSqError =     Math.pow((((2 * 1.0) + 0.5) – 1.2),2)
               + Math.pow((((2 * 2.0) + 0.5) – 4.1),2)
               + Math.pow((((2 * 3.0) + 0.5) – 8.8),2)
               = 2.672
```

For now, we are breaking this up into 3 steps. 1. making a data row class that stores each row by separating the dependent variable from an array of independent variables, 2.  making a data set class that can read a file and produce and save a list of data rows for later processing, and 3. making a linear regression class that can perform multiple linear regression and make a prediction based on the regression. 

To do this, modify four new classes in the [tabular](tabular/) package, [`DataRow`](tabular/DataRow.java), [`DataSet`](tabular/DataSet.java), [`Model`](tabular/Model.java) and [`LinearModel`](tabular/LinearModel.java).  

## DataRow

```mermaid
classDiagram
  class DataRow {
         -y: double
         -x: double[]
         +DataRow(y: double, x: double[])
         +getDependentVariable() double
         +getIndependentVariables() double[]
  }
      
```
A `DataRow` object will hold a `y` value and an `array`  of `x` values. (For the example above, this array would only be of length 1, but other data sets may have more than one `x` variable, so we really do need an `array`.)  A `DataSet` will hold an `ArrayList` of `DataRow` objects that is an `ArrayListDataRow>`.  The `getDependentVariable()` method gets `y` , and `getIndependentVariables()`  gets the array of independent variables `x`. The constructor for `DataRow` takes the `y` value and the array of `x` values as separate arguments to make it easier to store them.

## DataSet

```mermaid
classDiagram
  class DataSet {
         -data: ArrayList~DataRow~
         -numIndepVariables: int
         +DataSet(fileName: String) 
         +getRows() ArrayList~DataRow~
         +getNumIndependantVariables() int
  }
      
```
The `DataSet` class has the responsibility of reading the data from a data file.  Write a constructor that takes a `String` as its argument.  The `String` holds the name of the data file.  To keep things simple, assume that the data file contains, as its first row, the names of each variable.  Following this, the file contains the first y value followed by the x value(s) on a line by itself, then the next y value and the corresponding x values on the next line and so forth.  The file for the example data above might look like this:

```
quality, acidity
1.2, 1.0
4.1, 2.0
8.8, 3.0
```

The only real requirement is that the data file has commas between the entries.  You can use the `Scanner` class for this job, use `nextLine()` to get each row. Then use String's `split()` method to split the cells by comma into a `String[]`.  Assume for now that the data file will be correct, but you can have basic error handling to ignore rows that have fewer columns than the number of colums in the first line.

The `DataSet` class has methods to access the number of independent variables `getNumIndependantVariables()` and the `ArrayListDataRow>`, `getRows()`.

## LinearModel and Model

```mermaid
classDiagram

Model <|-- LinearModel

class Model {
   #trainingData : DataSet
   +Model(training: DataSet)
   #predict() double[]
   +predict(independentVar: double[])* double
   +sumSquaredError() double
}

class LinearModel {
  -coeff : double[]
  -changeRate : double
  +LinearModel(rate: double, training: DataSet)
  -initCoefficients() void
  +predict(independentVar: double[]) double
  +toString()
  -updateCoeff()
  
}
```

The linear model will perform linear regression on the `trainingData` and then make predictions based on the model. You will need to fill in the following constructor and methods:

1. `LinearModel(double rate, DataSet training)` - fill in the code based on the comments. At minimum, there should be 5 lines of code when you are finished, 2 assignments, a method call, and a loop that repeatedly calls `updateCoeff()`, hopefully until convergence.

2. `void initCoefficients()` - fill in the code based on the comments. The coefficients and the intercept should be initialized to values between -0.0001 and 0.0001

3. `double predict(double[] x)` a prediction can be computed as
$intercept + coef[0]*x[0] + ... + coef[n]*x[n]$ where $n$ is the number of values  in $x$.

4. `String toString()` - returns a string representation of the model such as `2.4*X0 + 1.0` or `3.0*X0 + 1.2*X1 + 4.0` or `-1.0*X0 + ... + 3.0*XN + 1.2`. (you'll need to add this method yourself and fill it in)

#### Extensions (optional)

If you finish this quickly, and you are interested in extending this, then there are two extensions that you could consider.

1. **saving the model to a text file**. Come up with a text format for a way to save the model that would be easy to read in to create a model that is the prediction
2. **loading the model from a text file**. Using the file from part one, make a constructor that takes the filename of the model and creates a `LinearModel`.

For each of the extensions, you'll need to design your own tests to make sure it is correct. Add the testing programs to the repository, and modify the autograding.json file to run the additional testing programs.



### Submission

When you submit your files to this repository they will be tested with the GitHub classroom autograding system. You can submit as many versions of each file until all of the tests pass.

The  tests will run the `TestLinearModel` program on the simple data set and the red wine data set. You should look at the results to see if the error is getting smaller and note how close to zero the error gets. You should also look for the linear model that is selected at each step, that should be gradually changing values of the coefficients.


*The results of the autograder are just so that you know how many tests passed.* Passing the tests is just a way to help you see if your code works correctly. Please add additional tests as necessary to make sure you know that your code is working. It does not directly address your learning of the material. 

In addition to the code, you should submit a narrative that discusses your learning experience from this assignment. *Make sure to update the CSC240 spreadsheet from the Java Review to update the support for what level of understanding you are at for any relevant learning outcomes.* Your narrative should include a discussion of the autograder results as well as any other tests you performed to make sure that your classes worked.

