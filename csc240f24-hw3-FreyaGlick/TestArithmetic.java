/**
 * Code Template Author: David G. Cooper
 * Submission by: Freya Glick
 * Date:
 * Purpose: Test Nodes that use Plus and Const
 */
import java.util.Random;

import binary.*;

public class TestArithmetic {
    private static Node randOperator(Node left, Node right) {
        int op = (int)(Math.random() * (4));
        switch (op) {
            case 0:
                return new Node(new Plus(),left,right);
            case 1:
                return new Node(new Minus(),left,right);
            case 2:
                return new Node(new Multiply(),left,right);
            case 3:
                return new Node(new Divide(),left,right);
            default:
                return null;
        }
    }
    private static Node randConstant() {
        Random rand = new Random();
        double num = rand.nextInt(20) + 1;

        return new Node(new Const(num));
    }

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            Node n1 = randConstant();
            Node n2 = randConstant();
            Node n3 = randConstant();
            Node n4 = randConstant();
            Node n5 = randOperator(n1, n2);
            Node n6 = randOperator(n3, n4);
            Node n7 = randOperator(n5, n6);

            System.out.println(n7.toString() +  " = " + n7.eval());
        }
    }
}
