package binary;
import java.util.Random;
/**
 * Code Template Author: David G. Cooper
 * Purpose: A Binary Tree class for Arithmetic evaluation
 */
public class Node implements Cloneable{
    private Node left;
    private Node right;
    private Op operation;
    protected int depth;

    public Node(Unop operation) {
        this.operation = operation;
        this.depth = 0;
    }
    public Node(Binop operation,Node left, Node right) {
        this.left = left;
        this.right = right;
        this.operation = operation;
        this.depth = 0; 
    }

    public double eval(double[] values) {
        if (operation instanceof Unop) {
            return ((Unop)operation).eval(values);
        } else if (operation instanceof Binop) {
            return Double.valueOf(String.format("%.2f", ((Binop)operation).eval(left.eval(values),right.eval(values))));
        } else {
            System.err.println("Error operation is not a Unop or a Binop!");
            return 0.0;
        }
    }
    public Object clone() {
        Object o = null;
        try {
            o = super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Node can't clone.");
        }

        Node b = (Node)o;
        if (left != null) {
            b.left = (Node)left.clone();
        }
        if (right != null) {
            b.right = (Node)right.clone();
        }
        if (operation != null) {
            b.operation = (Op)operation.clone();
        }
        return o;
    }
    public void addRandomKids(NodeFactory n, int maxDepth, Random rand) {
        if (depth == maxDepth) {
            this.left = n.getTerminal(rand);
            this.left.depth = this.depth + 1;

            this.right = n.getTerminal(rand);
            this.right.depth = this.depth + 1;
        } else {
            int i = rand.nextInt(n.getNumOps());
            if (i < 1) {
                this.left = n.getOperator(rand);
                this.left.depth = this.depth+1;

                this.left.addRandomKids(n, maxDepth, rand);
            } else {
                this.left = n.getTerminal(rand);
                this.left.depth = this.depth+1;
            }

            i = rand.nextInt(n.getNumOps());
            if (i < 1) {
                this.right = n.getOperator(rand);
                this.right.depth = this.depth+1;

                this.right.addRandomKids(n, maxDepth, rand);
            } else {
                this.right = n.getTerminal(rand);
                this.right.depth = this.depth+1;
            }
        }
    }
    public void traverse(Collector c) {
        c.collect(this);
        if (left != null) {
            left.traverse(c);
        }
        if (right != null) {
            right.traverse(c);
        }
    }
    public void swapLeft(Node trunk) {
        Node temp = this.left;
        this.left = trunk.left;
        trunk.left = temp;
    }
    public void swapRight(Node trunk) {
        Node temp = this.right;
        this.right = trunk.right;
        trunk.right = temp;
    }
    public boolean isLeaf() {
        return this.operation instanceof Unop;
    }

    public String toString() {
        if (operation instanceof Unop) {
            return operation.toString();
        } else {
            return "(" + left.toString() + " " + operation.toString() + " " + right.toString() + ")";
        }
    }
}
