// Creates methods that are guaranteed to continue until a valid vile is found
package Starters;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileReader;

public class FileGetter {

    public static BufferedReader getReader(String filename) {
        BufferedReader read = null;
        Scanner user = new Scanner(System.in);
        while (read == null) {
            try {
                FileReader fileReader = new FileReader(filename);
                read = new BufferedReader(fileReader);
            } catch (FileNotFoundException e) {
                System.out.println(filename + " not Found!");
                System.out.print("Enter filename: ");
                filename = user.nextLine();
            }
        }
        return read;
    }

    public static Scanner getScanner(String filename) {
        Scanner scan = null;
        Scanner user = new Scanner(System.in);
        while (scan == null) {
            try {
                scan = new Scanner(new File(filename));
            } catch (FileNotFoundException e) {
                System.out.println(filename + " not Found!");
                System.out.print("Enter filename: ");
                filename = user.nextLine();
            }
        }
        return scan;
    }
    public static void main(String[] args) {
        Scanner mine = FileGetter.getScanner("fake file");
        if (mine.hasNextLine()) {
            System.out.println(mine.nextLine());
        }

        BufferedReader read = FileGetter.getReader("fake file");
        try {
            System.out.println(read.readLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
