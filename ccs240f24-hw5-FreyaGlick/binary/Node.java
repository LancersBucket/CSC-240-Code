package binary;
/**
 * Code Template Author: David G. Cooper
 * Purpose: A Binary Tree class for Arithmetic evaluation
 */
public class Node {
    private Node left;
    private Node right;
    private Op operation;

    public Node(Unop operation) {
        this.operation = operation;
    }

    public Node(Binop operation,Node left, Node right) {
        this.left = left;
        this.right = right;
        this.operation = operation;
    }
    public double eval(double[] values) {
        if (operation instanceof Unop) {
              return ((Unop)operation).eval(values);
        } else if (operation instanceof Binop) {
              return ((Binop)operation).eval(left.eval(values),right.eval(values));
        } else {
              System.err.println("Error operation is not a Unop or a Binop!");
              return 0.0;
        }
    }

    public String toString() {
        if (operation instanceof Unop) {
            return operation.toString();
        }
        else {
            return "(" + left.toString() + " " + operation.toString() + " " + right.toString() + ")";
        }
    }
}
