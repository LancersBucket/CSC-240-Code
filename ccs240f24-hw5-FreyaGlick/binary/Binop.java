package binary;
/**
 * Code Template Author: David G. Cooper
 * Purpose: A base class for binary arithmetic operations
 */
public interface Binop extends Op {
     public double eval(double left, double right);
}