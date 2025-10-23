package evolution;
import java.util.ArrayList;
import java.util.Random;
import binary.Collector;
import binary.Node;
import binary.NodeFactory;
import tabular.*;

public class EvoTree implements Collector, Comparable<EvoTree>, Cloneable {
    private Node root;
    private ArrayList<Node> crossNodes;
    private double fitness;

    /**
     * @param - node The node to be collected.
     */
    public void collect(Node node) {
        // add node to crossNodes if it is not a leaf node
        if (!node.isLeaf()) {
            crossNodes.add(node);
        }
    }
    public void evalFitness(DataSet dataSet) {
        double fit = 0;
        for (DataRow row : dataSet.getRows()) {
            fit += Math.pow((eval(row.getIndependentVariables()) - row.getDependentVariable()),2);
        }
        fitness = fit;
    }
    public double getFitness() {
        return fitness;
    }
    
    public Object clone() {
        EvoTree o = null;
        Node r = null;
        try {
           o = (EvoTree)super.clone();
           r = (Node)root.clone();
           o.root = r;
        } catch (CloneNotSupportedException e) {
           System.out.println("EvoTree can't clone.");
        }
        return o;
    }

    public int compareTo(EvoTree t) {
        if (this.fitness < t.getFitness()) {
            return -1;
        } else if (this.fitness > t.getFitness()) {
            return 1;
        } else {
            return 0;
        }
    }
    
    public boolean equals(Object o) {
        if ((o != null) && (o instanceof EvoTree)) {
            if (this.compareTo((EvoTree)o) == 0) {
                return true;
            }
        }
        return false;
    }
    
    // DO NOT EDIT code below for Homework 8. 
    // If you are doing the challenge mentioned in 
    // the comments above the crossover method
    // then you should create a second crossover
    // method above this comment with a slightly 
    // different name that handles all types
    // of crossover.
    /**
     * This initializes the crossNodes field and
     * calls the root Node's traverse method on this
     * so that this can collect the Binop Nodes.
     */
    public void traverse() {
        crossNodes = new ArrayList<Node>();
        root.traverse(this);
    }
    /**
     * This returns a String with all of the binop Strings
     * separated by semicolons
     */
    public String getCrossNodes() {
        StringBuilder string = new StringBuilder();
        int lastIndex = crossNodes.size() - 1;
        for(int i = 0; i < lastIndex; ++i) {
            Node node = crossNodes.get(i);
            string.append(node.toString());
            string.append(";");
        }
        string.append(crossNodes.get(lastIndex));
        return string.toString();
    }
    /**
     * this implements left child to left child
     * and right child to right child crossover.
     * Challenge: additionally implement left to 
     * right child and right to left child crossover.
     */
    public void crossover(EvoTree tree, Random rand) {
        // find the points for crossover
        this.traverse();
        tree.traverse();
        int thisPoint = rand.nextInt(this.crossNodes.size());
        int treePoint = rand.nextInt(tree.crossNodes.size());
        boolean left = rand.nextBoolean();
        // get the connection points
        Node thisTrunk = crossNodes.get(thisPoint);
        Node treeTrunk = tree.crossNodes.get(treePoint);

        
        if(left) {
            thisTrunk.swapLeft(treeTrunk);
            
        } else {
            thisTrunk.swapRight(treeTrunk);
        }
        
    }
    public EvoTree() { 
        root = null; 
    }    
    public EvoTree(NodeFactory n, int maxDepth, Random rand) {
        root = n.getOperator(rand);
        root.addRandomKids(n, maxDepth, rand);
    }
    public String toString() { 
        return root.toString(); 
    }
    public double eval(double[] data) { 
        return root.eval(data); 
    }
}
