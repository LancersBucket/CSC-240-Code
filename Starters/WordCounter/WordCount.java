// Immutable count of words
public class WordCount implements Comparable<WordCount> {
    private String word;
    private int count;
    
    public WordCount(String word, int count) {
        this.word = word;
        this.count = count;
    }
    
    public String getWord() {
        return word;
    }
    public int getCount() {
        return count;
    }

    // Higher counts have a higher priority
    public int compareTo(WordCount other) {
        if (count > other.getCount()) {
            return -1;
        } else if (count < other.getCount()) {
            return 1;
        } else {
            return 0;
        }
    }

    public String toString() {
        return word + ": " + count;
    }
}
