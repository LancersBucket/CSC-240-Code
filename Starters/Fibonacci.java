package Starters;
import java.math.BigInteger;
import java.util.ArrayList;
/**
 * Fibonacci
 */
public class Fibonacci {

    private static BigInteger n2 = new BigInteger("1");
    private static BigInteger n1 = new BigInteger("1");
    private static ArrayList<BigInteger> cache = new ArrayList<BigInteger>();
    
    public static BigInteger fib(int x) {
        if (cache.size() < 3) {
            cache.add(new BigInteger("0"));
            cache.add(new BigInteger("1"));
            cache.add(new BigInteger("1"));
        }
        for (int i = 1; i <= x; i++) {
            if (cache.size() > i) {
                continue;
            }
            n2 = cache.get(i-2);
            n1 = cache.get(i-1);
            BigInteger temp = n1.add(n2);
            cache.add(temp);
        }

        return cache.get(x);

        // if (x<1) {
        //     return new BigInteger("0");
        // }
        // else if (x<3) {
        //     return new BigInteger("1");
        // }
        // else {
        //     BigInteger temp = n1.add(n2);
        //     n2 = n1;
        //     n1 = temp;
        //     return temp;
        // }
    }
    public static void main(String[] args) {
        int j = 10000;
        for (int i=1; i<=j; ++i) {
            fib(i);
        }
        System.out.println("The " + j + "th fibonacci number is: " + fib(j));
    }
}