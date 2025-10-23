package evolution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import tabular.DataSet;
import binary.*;

public class Generation {
    private DataSet data;
    private EvoTree[] trees;
    
    public Generation(int size, int maxDepth, String fileName) {
        data = new DataSet(fileName);
        trees = new EvoTree[size];
        Random rand = new Random();
        
        Binop[] ops = {new Plus(), new Minus(), new Mult(), new Divide()};
        for (int i = 0; i < trees.length; i++) {
            trees[i] = new EvoTree(new NodeFactory(ops, data.getNumIndependentVariables()), maxDepth, rand);
        }
    }
    
    public void evalAll() {
        for (int i = 0; i < trees.length; i++) {
            trees[i].evalFitness(data);
        }
        Arrays.sort(trees);
    }
    public ArrayList<EvoTree> getTopTen() {
        ArrayList<EvoTree> topTen = new ArrayList<EvoTree>();
        for (int i = 0; i < 10; i++) {
            topTen.add(trees[i]);
        }
        return topTen;
    }
    public void printBestFitness() {
        System.out.println("Best fitness: " + trees[0].getFitness());
    }
    public void printBestTree() {
        System.out.println("Best tree: " + trees[0].toString());
    }
    public void evolve() {
        Random rand = new Random();
        ArrayList<EvoTree> newTrees = new ArrayList<EvoTree>();
        for (int i = 0; i < trees.length/2; i++) {
            // ArrayList<EvoTree> top = getTopTen();
            // EvoTree t1 = (EvoTree)top.get(rand.nextInt(10)).clone();
            // EvoTree t2 = (EvoTree)top.get(rand.nextInt(10)).clone();

            EvoTree t1 = (EvoTree)trees[rand.nextInt(10)].clone();
            EvoTree t2 = (EvoTree)trees[rand.nextInt(10)].clone();

            t1.crossover(t2, rand);
            newTrees.add(t1);
            
            //t2.crossover(t1, rand);
            newTrees.add(t2);
        }
        EvoTree[] t = new EvoTree[0];
        trees = newTrees.toArray(t);
    }
}
