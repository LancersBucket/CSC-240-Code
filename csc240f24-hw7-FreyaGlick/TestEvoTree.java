import java.util.*;
import binary.*;
import evolution.EvoTree;

public class TestEvoTree {
    static int numIndepVars = 3;
    static int maxDepth = 5;
    static Random rand = new Random();
    public static void main(String[] args) {
        double[] data = {3.14, 2.78, 1.0};
        Binop[] ops = {new Plus(), new Minus(), new Mult(), new Divide()};
        NodeFactory n = new NodeFactory(ops,numIndepVars);
        EvoTree evoT1 = new EvoTree(n, maxDepth, rand);
        System.out.println(evoT1 + " = " + evoT1.eval(data));
        EvoTree evoT2 = new EvoTree(n, maxDepth, rand);
        System.out.println(evoT2 + " = " + evoT2.eval(data));
        evoT1.crossover(evoT2,rand);
        System.out.println("After crossover");
        System.out.println(evoT1 + " = " + evoT1.eval(data));
        System.out.println(evoT2 + " = " + evoT2.eval(data));
    }
}