package Starters;

import java.util.*;
abstract class Cipher {
  public String encrypt(String s) {
    StringBuffer result = new StringBuffer("");         // Use a StringBuffer
    StringTokenizer words = new StringTokenizer(s);     // Break s into words
    while (words.hasMoreTokens()) {                     // For each word in s
      result.append(encode(words.nextToken()) + " ");   //  Encode it
    }
    return result.toString();                            // Return the result
  } // encrypt()
  public String decrypt(String s) {
    StringBuffer result = new StringBuffer("");        // Use a StringBuffer
    StringTokenizer words = new StringTokenizer(s);    // Break s into words
    while (words.hasMoreTokens()) {                    // For each word in s
      result.append(decode(words.nextToken()) + " ");  //  Decode it
    }
    return result.toString();                       // Return the decryption
  } // decrypt()
  public abstract String encode(String word);            // Abstract methods
  public abstract String decode(String word);
} // Cipher

public class Program extends Cipher {
    public String encode(String word) {
        String str = "";
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c > 96 && c < 123) {
                c -= '0';
                int k = c-62;
                str += (char)(c+'0'-k*2-1);
            }
            else {
                str += c;
            }
        }
        return str;
    }
    public String decode(String word) {
        String str = "";
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c > 96 && c < 123) {
                c -= '0';
                int k = c-62;
                str += (char)(c+'0'-k*2-1);
            }
            else {
                str += c;
            }
        }
        return str;
    }
    public static void main(String args[]) {
        Program a = new Program();
        System.out.println(a.encrypt("abc zyx n"));
        System.out.println(a.decrypt("zyx abc m"));
    }
}
