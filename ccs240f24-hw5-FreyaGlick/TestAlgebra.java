/**
 * Code Template Author: David G. Cooper
 * Submission by: Freya Glick
 * Date:
 * Purpose: Test Nodes that use Plus and Const
 */
import java.util.Random;

import binary.*;

public class TestAlgebra {
    private static Node randOperator(Node left, Node right) {
        int op = (int)(Math.random() * (4));
        switch (op) {
            case 0:
                return new Node(new Plus(),left,right);
            case 1:
                return new Node(new Minus(),left,right);
            case 2:
                return new Node(new Mult(),left,right);
            case 3:
                return new Node(new Divide(),left,right);
            default:
                return null;
        }
    }
    private static Node randUnop() {
        Random rand = new Random();

        int coin = rand.nextInt(2);

        if (coin == 0) {
            double num = rand.nextInt(20) + 1;
            return new Node(new Const(num));
        }
        else {
            int var = rand.nextInt(3);
            return new Node(new Variable(var));
        }        
    }

    public static void main(String[] args) {
        double[][] var = {{3,1,2},{5,3,6}};
        
        for (int j = 0; j < 2; j++) {
            System.out.println("X0: " + var[j][0] + ", X1: " + var[j][1] + ", X2: " + var[j][2]);
            for (int i = 0; i < 5; i++) {
                Node n1 = randUnop();
                Node n2 = randUnop();
                Node n3 = randUnop();
                Node n4 = randUnop();
                Node n5 = randOperator(n1, n2);
                Node n6 = randOperator(n3, n4);
                Node n7 = randOperator(n5, n6);

                System.out.println(n7.toString() +  " = " + n7.eval(var[j]));
            }
        }
    }
}
