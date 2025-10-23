# CSC 240 Computer Science III
### Homework 5, Inheritance Part 2

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)

## Introduction

This Assignment is meant to help you learn how to extend and adapt an inheritence structure you already have and continue your experience with the binary tree data structure. You'll be implementing 1 extension class of the abstract class `Unop`, and you'll be modifying `Unop` to better handle this new extension class. Specifically, the `eval()` method in `Unop` will be changed and that will effect how `eval` will work in `Node`. In addition, in order to guarantee that future programmers don't try to use `Op` directly, `Op`,`Binop`,and `Unop` should be changed to interfaces, and the classes should implement the parents instead of extending them. In addition testing will need to change in order to test this additional classs. The classes and methods will be described in text and in UML below. Before you begin, download the [SelfAssessmentCSC240-HW5](SelfAssessmentCSC240-HW5.xlsx) excel file and fill out the first sheet as a preliminary self assessment. The file has additional sheets to fill out before each submission.

### Goals

1. More practice with Inheritance
2. Practice code reuse without backwards compatibility
3. Learning more UML
4. Practice using Interfaces

### Background

-	The oldest known book on arithmetic is the Ahmes Papyrus, written by an Egyptian scribe 35 centuries ago.  Fractions were apparently known at that time as well. A more ambitious problem involves unknown quantities, or variables.  This idea is hinted in the old problem: “Hau, its whole, its seventh, it makes nineteen.” Hmmm, sounds like the equation `x + x/7 = 19`.   By the Middle Ages (maybe 1200 A.D.?) the Arabic mathematician al-Khowarizmi had written books on the Hindu-Arabic number system, and on al jabr w’ al muquabalah, "the reunion and the opposition". From this apparently comes the English word algebra.




### The Problem

For this homework problem, turn the Arithmetic project from the last homework into the Algebra project, by copying the binary package from HW3 and adding a new class to the binary package named `Variable`. Objects of this class represent a variable, like `X0` or `X4`, whose value is determined sometime after it is defined. 


In the Arithmetic project, we created expressions like `((3 + 4) / (2 + 9))`.  We even were able to evaluate expressions like this.  Now we want to create (in the Algebra project) expressions like `((X0 – 3.14) + (((1.3 – (X1 / 2.0)) * (2.3 – X2)))`, where the expression knows how to evaluate itself if given an array of values for `X0`, `X1` and `X2`.  Of course, the tree representation of the above algebraic expression isn't really different.  It just has a new node type, the Variable node, and can be slightly more complex than the expressions you created before:










![AlgebreTree.png](AlgebraTree.png)





But how can we evaluate a tree like this?  The Xs must be given concrete values.  So, the `eval()` method for every `Node` must be given an array of values (`double[]` values) so that when this array is passed down to a `Variable`, it can select its value.  Thus a `Variable` node whose index is 2 should return `data[2]`.  So every `Unop` method `eval()` must also now be `eval(double[] values)`.



## Starting off

Copy the binary package from HW3, and Copy `TestArithmetic.java` and rename it to `TestAlgebra.java` 

This is the starting form of your files from the binary package of HW3: 

```mermaid
classDiagram
class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +eval()
}
      Node *-- Op
      Op <|-- Binop
      Op <|-- Unop
      Unop <|-- Const
      Binop <|-- Plus
      Binop <|-- Minus
      Binop <|-- Divide
      Binop <|-- Mult
      class Const{
         -value : double
         +eval() double
         +toString() String
      }
      
      class Binop {
         +eval(left: double, right: double)* double
      }

      class Unop {
         +eval()* double
      }
      class Plus{
          +eval(left, right) double
          +toString() String
      }
      class Minus{
          +eval(left, right) double
          +toString() String
      }
      class Mult{
          +eval(left, right) double
          +toString() String
      }
      class Divide{
          +eval(left, right) double
          +toString() String
      }
```

This is the ending form of your files in the binary package of this repository: 

```mermaid
classDiagram
class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +eval(values: double[])
}
      Node *-- Op
      Op <|.. Binop
      Op <|.. Unop
      Unop <|.. Const
      Unop <|.. Variable
      Binop <|.. Plus
      Binop <|.. Minus
      Binop <|.. Divide
      Binop <|.. Mult

      class Op {
          <<interface>>
      }

      class Const{
         -value : double
         +eval(values: double[]) double
         +toString() String
      }
      class Variable{
         -index : int
         +eval(values: double[]) double
         +toString() String
      }
      
      class Binop {
         <<interface>>
         +eval(left: double, right: double)* double
      }

      class Unop {
         <<interface>>
         +eval(values: double[])* double
      }
      class Plus{
          +eval(left, right) double
          +toString() String
      }
      class Minus{
          +eval(left, right) double
          +toString() String
      }
      class Mult{
          +eval(left, right) double
          +toString() String
      }
      class Divide{
          +eval(left, right) double
          +toString() String
      }

```

## Tasks

1. **Variable class:** Here is the scheme.  An object of type `Variable` is a `Unop` that holds an integer (its "index" or "subscript") whose value says if it is an `X0` or `X1` or `X2` or `XN` where `N` is the index.  When a Variable object is asked to evaluate itself, it uses its index variable to look in the `values` array to find its value, and returns this value.  The `eval()` method in `Node` will become `eval(double[] values)` and the calls to eval will need to change accordingly. The `eval()` method for `Binop` will not need to change but the `eval()` method for `Unop` will need to change, so the method header of `Const`'s `eval()` will need to change, but the behavior should not change. 

2. **Testing:** For this part of the assignment, create algebraic trees of a fixed size, just as you did for the Arithmetic project previously. 
    - Each tree should be a balanced binary tree, containing three binary Nodes (holding `Binop`s) and four terminal Nodes (holding `Unop`s. For the terminals, first flip a fair coin. If it comes up heads, choose a random integer constant in the range `[1, 20]`. If it comes up tails, choose a variable, randomly in the range `{X0, X1, X2}`. Have your `main()` method evaluate each tree twice, by using the values `{X0, X1, X2} = {3, 1, 2}` and `{X0, X1, X2} = {5, 3, 6}`.

 The output should look similar to the TestArithmetic with The prefix of the TestAlgebraFixed output. Below is an example of testing 2 trees with [1.0,2.0,3.0] then [2.0,1.0,0.0]:

 ```
When {X0,X1,X2} = {1.0,2.0,3.0}:
((16.0 / X0) - (7.0 * X1)) = 2.0

When {X0,X1,X2} = {2.0,1.0,0.0}:
((16.0 / X0) - (7.0 * X1)) = 1.0

When {X0,X1,X2} = {1.0,2.0,3.0}:
((X0 + X1) / (12.0 / 12.0)) = 3.0

When {X0,X1,X2} = {2.0,1.0,0.0}:
((X0 + X1) / (12.0 / 12.0)) = 3.0

```

### Submit 
Make sure to submit all .java files for your work, including a test file called `TestAlgebra.java` containing a main method that demonstrates that you can generate random algebraic trees that can evaluate themselves. These files should submitted to this repository. Make sure that TestAlgebra.java is in the root directory and that the other files used by `TestAlgebra.java` are in the correct directory so that `javac TestAlgebra.java` will compile all of the other submitted files as well. If your `Algebra` classes are in the binary package, then they should be in the binary directory as well, and if they are not in the binary package, then you will need to modify [TestAlgebraFixed.java](TestAlgebraFixed.java) to import the appropriate classes based on the package that they are in.


When you submit your files to this repository they will be tested with the GitHub classroom autograding system. You can submit as many versions of each file until all of the tests pass.

The  tests will run the `TestAlgebraFixed` program. If that doesn't pass, then make sure to fix your code until it does. In addition, the `TestAlgebra` program will be run. The specific format is important for this test to pass. In addition, you should be able to compute the arithmetic on the left hand side to make sure that the result matches what is on the right hand side. If it's not then there could be a problem with one or more of your operators or with the variable class.


*The results of the autograder are just so that you know how many tests passed.* Passing the tests is just a way to help you see if your code works correctly. Please add additional tests as necessary to make sure you know that your code is working. It does not directly address your learning of the material. 

In addition to the code, you should submit a narrative that discusses your learning experience from this assignment. *Make sure to update the CSC240 spreadsheet from the Java Review to update the support for what level of understanding you are at for any relevant learning outcomes.* Your narrative should include a discussion of the autograder results as well as any other tests you performed to make sure that your classes worked.


