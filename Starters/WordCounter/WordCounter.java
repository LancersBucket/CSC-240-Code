import java.util.TreeMap;
import java.util.Set;
import java.util.Map;
import java.util.Arrays;

public class WordCounter {
    TreeMap<String,Integer> wordCounts;

    public WordCounter() {
        wordCounts = new TreeMap<>();
    }

    public boolean countWord(String word) {
        if (wordCounts.containsKey(word)) {
            int oldCount = wordCounts.get(word);
            wordCounts.put(word,oldCount+1);
        } else {
            wordCounts.put(word,1);
        }
        return true;
    }
    // Returns a sorted list of words in decreasing order
    public WordCount[] getTopWords(int numWords) {
        Set<Map.Entry<String,Integer>> pairs = wordCounts.entrySet();
        WordCount[] allWords = new WordCount[pairs.size()];
        int i = 0;
        for (Map.Entry<String,Integer> pair : pairs) {
            WordCount currentWord = new WordCount(pair.getKey(), pair.getValue());
            allWords[i++] = currentWord;
        }
        Arrays.sort(allWords);

        WordCount[] topWords = new WordCount[numWords];
        for (int j = 0; j < numWords; j++) {
            topWords[j] = allWords[j];
        }
        return topWords;
    }
}