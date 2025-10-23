## CSC 240 Computer Science III
### Homework 6 - Refactoring Expression Building

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)


We are now ready to extend the Algebra project by writing code that will produce randomly generated expression trees of various sizes and shapes. You'll want to copy the entire `binary` package from HW5.

So far, the Expression Tree has been built externally by creating Terminal `Nodes` with `Unop`s and then adding the terminals to `Node`s that have `Binop`s which can then be added to other `Nodes`s with `Binop`s. One problem with this is that every time someone wants to generate an expression tree, they need to decide on the process. 

In this project we will be adding a way for `Node`s to grow themselves by utilizing "Factory" classes that will supply the raw materials. The factory will work similarly to `static` methods from the Algebra project that created random Nodes. There are 2 key differences. The first is that the functionality is put into a class rather than just being a static method. The second is that the creation of Nodes holding Binops doesn't require that the children exist before they can be created.

The process of modifying existing code to fit a new purpose is called *refactoring*. In our case, the new purpose is randomly generating arbitrarily shaped expression trees instead of balanced expression trees.


## Goals

1. Practice using Abstract Classes
2. Practice implementing the Cloneable interface
3. Practice making a Factory class
4. Practice Refactoring (modifying code so it is more reusable)

## Starting Off

The UML class diagram at this point looks something like this:

```mermaid
classDiagram
class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +eval(values: double[]) double
}
      Node *-- Op
      Op <|-- Binop
      Op <|-- Unop
      Unop <|-- Const
      Unop <|-- Variable
      Binop <|-- Plus
      Binop <|-- Minus
      Binop <|-- Divide
      Binop <|-- Mult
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
         +eval(left: double, right: double)* double
      }

      class Unop {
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
      class TestAlgebra {
          +main(args: String[] )$
	  +randOperator(left: Node,right:Node)$ Node
	  +randConst()$ Node
	  +randVariable()$ Node
	  +randLeaf()$ Node
      }
```



**First Steps:** copy your code from your AlgebraicTrees repository to this repository. Then check to see that your classes align with the UML diagram above. 

In this assignment, you will add the method `addRandomKids()` ([see below](#node)) as method in `Node`.  `addRandomKids()` will have the responsibility of adding new child nodes to a tree, until a specified maximum tree depth is reached.  `addRandomKids()` is easy when `operation` is a `Unop`.  It does nothing at all!  This is because they have no children.

`addRandomKids()` when `operation` is a `Binop` is a little bit trickier. To generalize the code as much as possible (for future extensibility), you will create one new factory classes, `NodeFactory`.  Think of this as a factory that can supply a `Node` object when asked.  `NodeFactory` will have a method `getOperator()` that supplies a Node with a `Binop`, either `Plus`, `Minus`, `Mult`, or `Divide`,  at random. `NodeFactory` will also have a method `getTerminal()` that provides a `Node` with either a `Const` or a `Variable`, again at random.



The UML class diagram should become something like this:

```mermaid
classDiagram
class Node {
          -lChild : Node
          -rChild : Node
          -op : Op
          +Node(op: Binop, lChild: Node, rChild: Node)
          +Node(op: Unop)
          +Node(op: Binop)
          +eval(values: double[]) double
          +clone() Object
          +addRandomKids(factory, maxDepth, rand) void
          
}
      Node *-- Op
      Op <|-- Binop
      Op <|-- Unop
      Unop <|-- Const
      Unop <|-- Variable
      Binop <|-- Plus
      Binop <|-- Minus
      Binop <|-- Divide
      Binop <|-- Mult

      class Op {
         +clone() Object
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
         +eval(left: double, right: double)* double
      }

      class Unop {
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

      class TestRefactored {
          int numIndepVars$
          int maxDepth$
          Random rand$
          +main(String[] args)$
      }
      
```




## Node Factory

```mermaid
classDiagram
class NodeFactory {
         -Node[] currentOps
         -int numIndepVars;
         +NodeFactory(binops: Binop[], numVars: int) 
         +getOperator(Random rand)  Node
         +getTerminal(Random rand) Node 
         +getNumOps() int
         +getNumIndepVars() int 
}
```
The `NodeFactory` ([see below](#nodefactory)) needs to know the set of binary operators to choose from and the number of independent variables.  So, its constructor will take as an argument a `Binop[]` array that contains one of each of the four types of `Binop` and an `int` with the number of independent variables.  It then creates an array of nodes and makes a `Node` for each `Binop` and stores it as a member variable. It also stores the number of independent variables as a member variable. 

When `NodeFactory` is asked (through its `getOperator()` method) to supply an operator, it will randomly choose one of the `currentOps` and return a clone of the selected `Node`.  This implies that the top-level `Op` class will have to implement the `Cloneable` interface, as was be described in the lecture.  (The code for `Op`’s `clone()` method is exactly the same as that shown for `SimpleClass` in the lecture notes.)  Since all of the operations derive from `Op`, they will be `Cloneable` also, with no additional work on our part to get a shallow clone.

The `getTerminal()` method chooses a random number between 0 and `numIndepVars`.  If this random number is less than `numIndepVars`, a  `Node` is instantiated with a new `Variable` whose index is the random number.  Thus the index held by a `Variable` object will lie between 0 and `numIndepVars`-1.  If the random number equals `numIndepVars`, a `Node` instantiated with a `Const` is returned (with its value a random double in [0, 1} ).

## Node depth
Now for the `Node` method `addRandomKids()`.  This method needs to be supplied with (i.e., has as arguments) a `NodeFactory` object, an `int` specifying the maximum tree depth, and a `Random` object (a single `Random` object will be created for the entire program, and passed around as necessary).  To ensure that the trees created don’t get too large, each and every `Node` will now hold an `int` (call it depth) that records how far down in the tree it is.  When a Node object is first created (i.e., by its constructor), it has depth zero.  When a `Node` is added to a tree, its depth variable is set to be one larger than that of its parent.

## Node - Add Random Kids

### node alg
When the addRandomKids() method is called for a `Node` node `n`, it works like this ([see below](#Node)):

1.	If `n`’s depth is equal to `maxDepth`, the tree shouldn’t be enlarged any further.  Set both its left and right children to be terminals (i.e., call `getTerminal()` for both, and set the depth of these new terminals to n’s depth plus 1.
2.	Otherwise, the tree continues to grow.  First add a left child, by choosing a random number between 0 and (`numOperators` + `numIndepVars`). 
3.	If this number is less than `numOperators`, add a new operator as the left child (by calling `getOperator()`). Set the new child’s depth to one larger than n’s depth.  Then call the new child’s `addRandomKids()` method.  This is the recursive step that keeps the tree building process going.  The recursion stops when a terminal is created, since the addRandomKids() for terminal types  returns immediately, having done nothing at all.
4.	Otherwise, add a terminal as the left child (by calling getTerminal())  Again, set the new child’s depth appropriately..
5.	Repeat this process for the right child.

In summary, here are the classes and methods you need to produce:

## NodeFactory

use the [above description](#node-factory) to fill in the methods

`NodeFactory`:

```java
package binary;
import java.util.Random;

public class NodeFactory {
    private int numIndepVars;
    private Node[] currentOps;
    NodeFactory(Binop[] b, int numVars) {
        //add 
    }
    public Node getOperator(Random rand) {
        // add
    }
    public int getNumOps() {
        // add 
    }
    public Node getTerminal(Random rand) {
        // add
    }
    public int getNumIndepVars() {
        // add
    }
}
```

## Op

In `Op`:


```java
public Object clone() {
	Object o = null;
        try {
            o =  super.clone();
        }
        catch(CloneNotSupportedException e) {
            System.out.println("Op can't clone.");
        }
        return o;
    }
}
```

## Node

In `Node`:

```java
import java.util.Random;
```



```java
protected int depth;
```

use the [above algorithm](#node-alg) to fill in the method

```java
  public void addRandomKids(NodeFactory n, int maxDepth, Random rand) 
   {
        // use the [above algorithm](#node)
   }
```

```java
  public Object clone() {
    Object o = null;
    try {
       o =  super.clone();
    }
    catch(CloneNotSupportedException e) {
       System.out.println("Node can't clone.");
    }
    Node b = (Node) o;
    if(lChild != null) {
        b.lChild = (Node) lChild.clone();
    }
    if(rChild != null) {
       b.rChild = (Node) rChild.clone();
    }
    if(operation != null) {
       b.operation = (Op) operation.clone();
    }
    return o;
  }
```

## Test Refactored 
Here is my class `TestRefactored`:

```java
import java.util.Random;
import binary.*;

public class TestRefactored {
    static int numIndepVars = 3;
    static int maxDepth = 5;
    static Random rand = new Random();
    public static void main(String[] args) {
        double[] data = new double[3];
        data[0] = 3.14;
        data[1] = 2.78;
        data[2] = 1.0;
        Binop[] ops = {new Plus(), new Minus(), new Mult(), new Divide()};
        NodeFactory n = new NodeFactory(ops, numIndepVars);
        Node root = n.getOperator(rand);
        root.addRandomKids(n, maxDepth, rand);
        String s = root.toString();
        System.out.println(s + " = " + root.eval(data));
    }
}
```

This produces, on two successive runs:  


(X0 - ((X0 + X2) - ((((X2 - X1) / X2) + ((0.66 - X2) * (X0 / X1))) * ((X0 / X1) / ((X1 * 0.35) - (0.81 / X1)))))) = -4.54



((((X0 + (0.32 - X2)) * (0.37 + X2)) * X2) + (0.48 - ((X1 - (X2 * X2)) + 0.76))) * (((((0.84 - 0.76) + 0.36) / 0.31) + X2) + X2)) = 4.45 


(To get a double `x` to print out with 2 digits after the decimal point you can use `String.format("%.2f", x)`.  )

One big tip: Make sure you’ve imported `java.util.Random` in every file, so that the Random class is known. 

### Submit 
Make sure to submit all .java files for your work, including a test file called `TestRefactored.java` containing the code described above. These files should submitted to this repository. 


When you submit your files to this repository they will be tested with the GitHub classroom autograding system. You can submit as many versions of each file until all of the tests pass.

The  tests will run the `TestRefactored` program. If that doesn't pass, then make sure to fix your code until it does. In addition, look at the output. It should be similar to the output shown above.


*The results of the autograder are just so that you know how many tests passed.* Passing the tests is just a way to help you see if your code works correctly. Please add additional tests as necessary to make sure you know that your code is working. It does not directly address your learning of the material. 

In addition to the code, you should submit a narrative that discusses your learning experience from this assignment. *Make sure to update the CSC240 spreadsheet from the Java Review to update the support for what level of understanding you are at for any relevant learning outcomes.* Your narrative should include a discussion of the autograder results as well as any other tests you performed to make sure that your classes worked.


