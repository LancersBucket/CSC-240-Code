import java.util.Scanner;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        WordCounter counter = new WordCounter();
        WordCounter bigramCounter = new WordCounter();
        try {
            Scanner s = new Scanner(new File("WordCounter/RedRecordIdaBWells.txt"));
            
            String prev = null;
            while (s.hasNext()) {
                String current = s.next();
                counter.countWord(s.next());
                if (prev != null) {
                    bigramCounter.countWord(prev + " " + current);
                }
                prev = current;
            }
            s.close();
        } catch (Exception e) {
        }
        WordCount[] topTen = counter.getTopWords(200);
        for (WordCount count : topTen) {
            System.out.println(count);
        }
        WordCount[] topTenBigrams = bigramCounter.getTopWords(200);
        for (WordCount count : topTenBigrams) {
            System.out.println(count);
        }
    }
}
