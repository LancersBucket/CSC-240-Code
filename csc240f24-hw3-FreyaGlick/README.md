<!--
**Note**: This file was designed for GitHub Markdown for viewing at github.com. Please view it there. If you render it on Visual Studio code, then it may not render everything correctly, and could lead to confusion. Thank you!
-->

# CSC 240 Computer Science III
### Homework 3, Inheritence - Part 1

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)

## Introduction

This Assignment is meant to help you learn how to use inheritence, composition, and introduce you to the binary tree data structure. You'll be implementing 3 extension classes of an abstract class `Binop`, and you'll be adding a `toString()` method to all concrete classes. The `eval()` method (provided) and the `toString()` method (you'll write) of `Node` will introduce you to structural recursive evaluation. The classes and methods will be described in text and in UML below. Before you begin, download the [SelfAssessmentCSC240-HW3](SelfAssessmentCSC240-HW3.xlsx) excel file and fill out the first sheet as a preliminary self assessment. The file has additional sheets to fill out before each submission.

## Goals

1. Practice using Inheritance
2. Practice using Composition
3. Learning more UML
4. Understanding recursive evaluation (`Node.eval()` and `Node.toString()`)

## Starting off


Files already included are in the [binary](binary) package:

1. [Node.java](binary/Node.java) - This holds the operator and the 2 subnodes (if the operator is a `Binop`).
2. [Op.java](binary/Op.java) - The base class for operations.
2. [Binop.java](binary/Binop.java) - An `Op` that does a binary operation.
2. [Unop.java](binary/Unop.java) - An `Op` that does a single operation.
3. [Const.java](binary/Const.java) - A `Unop` that is a constant.
4. [Plus.java](binary/Plus.java) - A `Binop` that does addition.

And one file for testing is not in a package.

7. [TestArithmetic.java](TestArithmetic.java) - This tests the ability to build Arithmetic Trees using `Node`s and their subclasses.

This is the starting form of your files:

<!--
**Note**: The below diagram should not be viewed as raw text and may not render correctly in Visual Studio Code. Please view the assignment directions on the web at your github repository. (Or print the web version to a pdf and view that.) 
-->

```mermaid
classDiagram

 class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +eval() double
      }

      Node *-- Op
      Op <|-- Binop
      Op <|-- Unop
      Unop <|-- Const
      Binop <|-- Plus
      class Const{
         -value : double
         +Const(value: double)
         +eval() double
      }
     
      class Binop {
         +eval(left: double, right: double)* double
      }

      class Unop {
         +eval()* double
      }
      class Plus{
          +eval(left: double, right: double) double
      }
```

This is the ending form of your files: 

<!--
**Note**: The below diagram should not be viewed as raw text and may not render correctly in Visual Studio Code. Please view the assignment directions on the web at your github repository. (Or print the web version to a pdf and view that.) 
-->

```mermaid
classDiagram

class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +eval() double
          +toString() String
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
         +Const(value: double)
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

## Tasks

1. The task is to extend the Arithmetic example from the course notes to include classes `Minus`, `Mult` and `Divide`.
     - Each of these should implement the inherited abstract `eval()` method to perform the correct operations.
     - For each class, including the ones already provided, write a `toString()` method that returns a `String` containing a text version of the object.
     - The `toString()` method on Node will need to either return the `toString()` of the `Unop`, if the operation is a `Unop` or it should recursively expand the parts of the node.  For example, if the expression tree is  

![expressionTree.png](expressionTree.png)


Then this would be built using the following code: 

```java
Node c1 = new Node(new Const(3));
Node c2 = new Node(new Const(5));
Node c3 = new Node(new Const(1));
Node c4 = new Node(new Const(4));

Node b1 = new Node(new Mult(),c1,c2);
Node b2 = new Node(new Divide(),c3,c4);
Node b3 = new Node(new Plus(),b1,b2);

System.out.println(b3.toString());

```
The last call on `b3` (the '+' Node) should produce the `String`
 
`((3.0 * 5.0) + (1.0 / 4.0))`.
  
The `toString()` should be implemented the same as the way the `eval()` method in Node works: recursively. For example, if the top `Node` has a `Plus` operation, it creates a `String` with an opening parenthesis `"("`, then calls its left child to return a String (which is then concatenated), then concatenates the `operation.toString()`, `" + "`, then calls its right child to return a String (which is concatenated), then concatenates `")"`. The method `toString()` returns the resultant `String`.

2. Rewrite the `TestArithmetic` class so that its `main()` method produces five random arithmetic problems of length four (i.e., having four nodes with `Const` operations separated by three Nodes with `Binop` operations).  Constants should be integers chosen at random in the range [1, 20].  Binary operators should be chosen randomly from the four that are available {+, -, *, /}. For each arithmetic problem, you should print out the result of your `toString()` method applied to the root node, then an equals sign, then the result of `eval()`, producing something like this:

```
((16.0 / 16.0) - (7.0 * 17.0)) = -118.0
((4.0 + 17.0) / (12.0 / 12.0)) = 21.0
((14.0 - 4.0) + (1.0 / 20.0)) = 10.05
((18.0 + 15.0) / (5.0 / 10.0)) = 66.0
((4.0 / 5.0) + (5.0 * 7.0)) = 35.8
```

You might find it convenient (as I did) to create methods `private static Node randOperator(Node left, Node right)` and `private static Node randConstant()` within `TestArithmetic`. 
You should submit your `.java` files to this repository.

## Requirements

1. the above classes `Node`, `Plus`, `Minus`, `Mult`, and `Divide` must have the specified fields and methods.
2. all specified class files should be in the [binary](binary) directory
3. `TestArithmetic` and any other testing programs that you would like to include should be in the base directory, and should not be in the binary package. Instead, they should import the classes from the binary package that are used.
4. each file should have comments that include the author's name
5. all tests should pass
6. Write a short narrative of how much you learned by doing this assignment.
   - to assist with the narrative, use the [SelfAssessmentCSC240-HW3](SelfAssessmentCSC240-HW3.xlsx) excel file before starting, and for each submission. Your narrative should reflect on the below concepts as well as overall learning goals for the course.

### Submission

When you submit your files to this repository they will be tested with the GitHub classroom autograding system. You can submit as many versions of each file until all of the tests pass.

The  tests will run the `TestArithmetic` program and look for specific outputs.There are 5 tests. 


*The points for the autograder are just so that you know how many tests passed.* Passing the tests is just one way to see if your code works correctly. Please add additional tests if necessary. Passing tests does not directly address your learning of the material. 

In addition to the code, you should submit a narrative that discusses your learning experience from this assignment. *Make sure to update the CSC240 spreadsheet from the Java Review to update the support for what level of understanding you are at for any relevant learning outcomes.* Your narrative should include a discussion of the autograder results as well as any other tests you performed to make sure that your classes worked.


