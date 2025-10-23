package Starters;

/**
 * File Name: Rectangle.java
 * Course: CSC240
 * Task: add compareTo method. 
 *       Remember when this < other return negative number 
 *                when this == other return 0
 *                when this > other return positive number
 *  
 */
public class Rectangle implements Comparable<Rectangle>
{
   private double length, width;
   private String name;
   public Rectangle(double l, double w, String n)
   {
      length = l;
      width = w;
      name = n;
   }

   public int compareTo(Rectangle r) {
      double localArea = this.length*this.width;
      double remoteArea = r.length*r.width;
      if (localArea == remoteArea) {
         double localPerim = this.length*2+this.width*2;
         double remotePerim = r.length*2+r.width*2;
         
         if (localPerim == remotePerim) {
            return 0;
         } else if (localPerim < remotePerim) {
            return -1;
         } else {
            return 1;
         }
      } else if (localArea < remoteArea) {
         return -1;
      } else {
         return 1;
      }
   }

   /*
    * @return name followed by area followed by perimeter
    */
   public String toString()
   {
      return name + " : " + length*width + " : " + 2*length+2*width;
   }
}
