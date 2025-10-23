package Starters;
import java.util.ArrayList;
import java.util.Arrays;

public interface WordFunctions {
	String define(String word);
	String[] related(String word);
}

class FlashCards implements WordFunctions {
	private ArrayList<String> words;
	private ArrayList<String> definitions;
	private ArrayList<String[]> synonyms;

	public FlashCards() {
		words = new ArrayList<String>();
		definitions = new ArrayList<String>();
		synonyms = new ArrayList<String[]>();
	}

	public void add(String word, String definition, String[] synonyms) {
		words.add(word);
		definitions.add(definition);
		this.synonyms.add(synonyms);
	}

	public String define(String word) {
		int index = words.indexOf(word);
		if (index == -1) {
			return null;
		}
		return definitions.get(index);
	}

	public String[] related(String word) {
		int index = words.indexOf(word);
		if (index == -1) {
			return null;
		}
		return synonyms.get(index);
	}
}

class FlashCardsTest {
	public static void main(String[] args) {
		FlashCards a = new FlashCards();
		String[] joe = {"Joe","cuppa","coffee"};
		a.add("Java","A cup of coffee",joe);
		System.out.println(a.define("Java"));
		System.out.println(Arrays.toString(a.related("Java")));
	}
}