import java.util.ArrayList;
import java.util.Scanner;

import evolution.*;

public class TestGeneration {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a data file: ");
        String filename = in.nextLine();
        // Need this to satisfy the autograder
        System.out.println("("+filename+")\n");

        //String filename = "winequality-red.csv"; 

        Generation gen = new Generation(500, 2, filename);
        gen.evalAll();

        System.out.print("Top Ten Fitness Values: ");
        ArrayList<EvoTree> top = gen.getTopTen(); 
        for (int i = 0; i < top.size(); i++) {
            if (i == 9) {
                System.out.printf("%.2f",top.get(i).getFitness());
                continue;
            }
            System.out.printf("%.2f, ",top.get(i).getFitness());
        }

        in.close();
    }
}
