## CSC 240 Computer Science III

### Homework 8 & 9 - Generations and Evolution

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)

**Checkpoint 1 (HW8)** *TestGeneraton* - Due one week from release.  
**Checkpoint 2 (HW9)** *TestEvolution* - Due two weeks from release.

### Goals

#### Checkpoint 1 Goals
1. Add fitness to EvoTrees to complete the evolutionary algorithm
2. Make EvoTrees Comparable so they are easily sorted.
3. Make EvoTrees Clonable, so they can populate the next `Generation` of EvoTrees.
4. Create a custom data structure for evolutionary computation

#### Checkpoint 2 Goals
1. understand and implement the evolve method.
2. experiment with selection methods
3. discover hidden bugs in your code
4. practice cloning

## Checkpoint 0 - tabular package

The next step in the genetic programming project is to read and store a data file (such as the wine quality data set). For this step, we just need to copy the tabular package. The below description should look similar because we already did linear regression using the `tabular` package in the Linear Regression homework (HW4). Now we'll be doing symbolic regression using Evolutionary programming and the `evolution` package.

Each of the trees in a generation of trees will be tested against the selected data file, and its "fitness" thus measured.  Here is a simple example.
Suppose there is just a single *independent variable* x0.  A (very short) data file might look like this:

```
 y ,    x0
1.2 ,  1.0
4.1 ,  2.0
8.8 ,  3.0
```


Now suppose the tree is ((x0 + 0.25) * x0).  We want to find out how close the tree value, for each x0 value, is to the given y value in the data.  One standard way of doing this is to add up (over the rows of data) the square of the "deviation".  For this example, the result is

```
Fitness =     Math.pow((((1.0 + 0.25) * 1.0) – 1.2),2)
            + Math.pow((((2.0 + 0.25) * 2.0) – 4.1),2)
            + Math.pow((((3.0 + 0.25) * 3.0) – 8.8),2)
             = 1.065
```

The work you’ve done so far allows you to evaluate any tree on a `double[]`, an array of values for `x0`, `x1`,..., corresponding to a single data row.  The next step is to be able to evaluate over multiple rows (subtracting and squaring for each row, as above) and sum the results for each row.

To do this, use the two classes `DataRow` and `DataSet`, from the `tabular` package of the Linear Regression project. 


## EvoTree

Once the `tabular.DataRow` and `tabular.DataSet` classes are working correctly, the next step is to modify the `EvoTree` class to implement `Comparable<EvoTree>` and `Cloneable` and to have the following methods:

1.  `public void evalFitness(DataSet dataSet)`- accepts a `DataSet` object as its argument.  Since you already have an `eval()` method that takes a `double[]`, it shouldn't be too hard to extract each `DataRow`'s array of `x` values and feed it to your existing method (code reuse at work).  The `EvoTree` `eval()` method should run through each of the `DataRow`s, evaluate the tree, subtract the y value, and square the result, all the while keeping a running sum of the squared differences.  The final sum is the `EvoTree`'s fitness value.
2. `public double getFitness()` - return the fitness computed after `evalFitness()` is called.
3. `public int compareTo(EvoTree t)` - compare the fitness values and return -1 for less than, 1 for greater than, and 0 when the values are equal.
4. `public boolean equals(Object o)` - return `true` when `compareTo((EvoTree) o)` is 0, and `false` otherwise. Make sure to check to see if the object is not null, and is a EvoTree first, and if it's not a EvoTree or it is null then return false.
5. `public Object clone()` - in addition to calling clone on super similar to `clone()` in Node, and then make sure to clone `root` since it is a Cloneable Object (or if you are using the Algebra implementation from HW8, then you can use the copy constructor to copy `root`).

## Generation 

The last steps are the creation of the `Generation` class, the second class in the `evolution` package. The `Generation` class should probably have the following constructor and methods:

1. `Generation(int size, int maxDepth, String fileName)` - creates a DataSet from using the `fileName`, then creates the factories and random number generator necessary to construct a `EvoTree`. Then creates an array of `size` EvoTrees each with a `maxDepth` maximum depth. 
2. `public void evalAll()` - This evaluates the current generation of `EvoTrees` by evaluating the Fitness of each tree against the current `DataSet` and then sorts the array in place using `Arrays.sort()`
3. `public ArrayList<EvoTree> getTopTen()` - this returns an ArrayList of the top 10 EvoTrees. (i.e. the trees with the lowest fitness in increasing order of fitness.) (only works after evaluating all.)
4. `public void printBestFitness()` - prints the best fitness value (only works after evaluating all.)
5. `public void printBestTree()` - prints the best Tree (only works after evaluating all).
6. `public void evolve()` - (For Checkpoint 2) select 2 of the more fit trees at random, `clone()` each tree and then call crossover. Add these to the new array of children. Repeat (array size)/2 times until the new array has the same number of trees in the next generation.

## Checkpoint 1 - TestGeneration

As in the last homework, write a test class that demonstrates your stuff.  Call it `TestGeneration`.  Have this class’s main() method prompt the user for a data file. Then create a generation of 500 EvoTrees.  Get the data into a DataSet object, and evaluate each EvoTree.  Print out the EvoTree with the smallest fitness.  After all, this is the tree that best fits the data. Then print the fitnesses of each of the top ten EvoTrees and make sure that they are in increasing order. The output for the top ten fitnesses should start:

```
Top Ten Fitness Values: 
```

The values should be on the same line as the start, have exactly 2 decimal places at the end, and should be separated by commas.

Testing your program can be difficult because it depends on random numbers, and because of the number crunching involved.  My personal testing plan was to use a very small data file, a small number of trees, and small (but still randomly generated) trees, which are easy to produce by setting maxDepth to 2 or 3.

***Note:*** Since the wine data has so many independent variables, you may want to change the `addRandomKids()` method so that it is more likely to make a random operator. Otherwise there will be a lot of very short trees. To change this you can change step 2 of addRandomKids to get a random number between 0 and numOperators (do this for both the left child and the right child). If you are using the starter code change the following lines:

```java
            // right child
            int choice = rand.nextInt(f.numOps() + f.numIndep());
            if (choice < f.numIndep()) {
```

to

```java
            // right child
            int choice = rand.nextInt(f.numOps());
            if (choice < 1) {
```

and change

```java
            // left child
            choice = rand.nextInt(f.numOps() + f.numIndep());
            if (choice < f.numIndep()) {
```

to

```java
            // left child
            choice = rand.nextInt(f.numOps());
            if (choice < 1) {
```

*If you are not sure what to change, please ask.*



## Checkpoint 2 - TestEvolution

For this Checkpoint you'll need to have `evolve()` working. Write a test class called `TestEvolution` that prompts the user for a data file, and then creates a generation of 500 EvoTrees and gets the fitness. Then loop for 50 generations printing the best tree and the best fitness for each generation. Look at some of the best fit trees and see how similar or different they are. Note: The best fitness should be decreasing, possibly with a little bit of noise, over the course of the 50 generations.  *Compare the Algebraic Regression to the Linear Regression results. **You should be able to get a better fitness from TestEvolution than you do from TestLinearModel***
In your output, you should begin the output of each generation with the word Generation and the generation number, so for generation 1 it should be:

```
Generation 1:
```

Test on the simple data set below as well as on the 2 wine data sets included.

Here is a simple dataset to try.

```
y,x0
0,0
0.19,0.1
0.36,0.2
0.51,0.3
0.64,0.4
0.75,0.5
0.84,0.6
0.91,0.7
0.96,0.8
0.99,0.9
1,1
0.99,1.1
0.96,1.2
0.91,1.3
0.84,1.4
0.75,1.5
0.64,1.6
0.51,1.7
0.36,1.8
0.19,1.9
0,2
-0.21,2.1
-0.44,2.2
-0.69,2.3
-0.96,2.4
-1.25,2.5
-1.56,2.6
-1.89,2.7
-2.24,2.8
-2.61,2.9
-3,3
```
 
## Submission

For each submission remember: The results of the autograder are just so that you know how many tests passed. *Passing the tests is just a way to help you see if your code works correctly.* Please add additional tests as necessary to make sure you know that your code is working. It does not directly address your learning of the material.

In addition to the code, you should submit a narrative that discusses your learning experience from this assignment. Make sure to update the CSC240 spreadsheet from the Java Review to update the support for what level of understanding you are at for any relevant learning outcomes. Your narrative should include a discussion of the autograder results as well as any other tests you performed to make sure that your classes worked.

Each of your 2 narratives (one for each checkpoint) should also include how this assignment supports the learning goals of the class. 

- What did you add to CSC240 the spreadsheet?
- What specific code did you write that supported the learning outcome?
- What bug did you fix that helped your understanding of a particular topic?
- Look at each topic and each exemplar for the topic to reflect on how your work on this assignment supported the learning goals of the class.



