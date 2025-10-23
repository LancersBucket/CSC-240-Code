import java.util.Scanner;
import evolution.*;

public class TestEvolution {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a data file: ");
        String filename = in.nextLine();
        //String filename = "winequality-red.csv";
        // String filename = "simpleTest.csv";

        // Need this to satisfy the autograder
        System.out.println("("+filename+")\n");

        Generation gen = new Generation(500, 5, filename);

        for (int i = 1; i < 51; i++) {
            gen.evalAll();
            System.out.println("Generation " + i + ":");
            gen.printBestTree();
            gen.printBestFitness();
            System.out.println("");
            
            // System.out.print("Top Ten: ");
            // for (EvoTree t : gen.getTopTen()) {
            //     System.out.println(t.toString() + " [" + t.getFitness() + ",");
            // }
            gen.evolve();
        }

        in.close();
    }   
}
