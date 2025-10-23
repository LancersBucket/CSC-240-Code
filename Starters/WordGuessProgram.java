package Starters;
// Author: David G. Cooper
// Source: Java, Java, Java, Chapters 4, 8, and 11
import java.io.*;
import java.io.BufferedReader;
//import java.io.FileReader;
import java.io.FileNotFoundException;
import java.util.Scanner;


interface IPlayer {
    public String makeAMove(String prompt);
}
interface UserInterface {
    public String getUserInput();
    public void report(String s);
    public void prompt(String s);
}

class KeyboardReader implements UserInterface {
	private BufferedReader reader;
	public KeyboardReader() {
		reader = new BufferedReader(new InputStreamReader(System.in));
	}
	public String getUserInput() {
		return readKeyboard();
  	}
  	public int getKeyboardInteger() {
		return Integer.parseInt(readKeyboard());
  	}
  	public double getKeyboardDouble() {
		return Double.parseDouble(readKeyboard());
  	}
  	public void prompt(String s) {
		System.out.print(s);
  	}
  	public void report(String s) {
		System.out.print(s);
  	}
  	private String readKeyboard() {
		String line = "";
		try {
			line = reader.readLine();
      	} catch (IOException e) {
			e.printStackTrace();
      	}
      	return line;
  	}
}
class WordGameUI implements UserInterface {
	public String getUserInput() { return "A";}
	public void report(String s) {
		System.out.println(s);   
	}
	public void prompt(String s) {
		report(s);   
	}
}

interface CLUIPlayableGame extends IGame {
    public abstract void play(UserInterface ui);
} 

interface IGame {
    public String getGamePrompt();
    public String reportGameState();
}

abstract class TwoPlayerGame {
	public static final int PLAYER_ONE = 1;
	public static final int PLAYER_TWO = 2;
	protected boolean onePlaysNext = true;
	protected int nComputers = 0;     // How many computers
									// Computers are IPlayers
	protected IPlayer computer1, computer2;
	public void setPlayer(int starter) {
		if (starter == PLAYER_TWO)
		onePlaysNext = false;
		else onePlaysNext = true;
	} //setPlayer()
	public int getPlayer() {
		if (onePlaysNext)
		return PLAYER_ONE;
		else return PLAYER_TWO;
	} //getPlayer()
	public void changePlayer() {
		onePlaysNext = !onePlaysNext;
	} //changePlayer()
	public int getNComputers() {
		return nComputers;
	}
	public String getRules() {
		return "The rules of this game are: ";
	}
	public void addComputerPlayer(IPlayer player) {
		if (nComputers == 0)
		computer2 = player;
		else if (nComputers == 1)
		computer1 = player;
		else
		return;  // No more than 2 players
		++nComputers;
	}
		public abstract boolean gameOver();// Abstract Methods
		public abstract String getWinner();
	} //TwoPlayerGame

class WordGuess extends TwoPlayerGame implements CLUIPlayableGame {
	private String secretWord;
	private StringBuffer currentWord;
	private StringBuffer previousGuesses;
	private int unguessedLetters;
	private String[] options;
	private int numOptions;

	public WordGuess() {
		String filename = "Starters/small-file.txt";
		try {
			//getChoicesBufferedReader(filename);
			getChoicesScanner(filename);
			secretWord = getSecretWordChoice();
		} catch (FileNotFoundException e) {
			secretWord = getSecretWord();
		} catch (IOException f) {
			secretWord = getSecretWord();
		}

		currentWord = new StringBuffer(secretWord);
		previousGuesses = new StringBuffer();
		for (int k = 0; k < secretWord.length(); k++)
		currentWord.setCharAt(k,'?');
		unguessedLetters = secretWord.length();
	} // WordGuess()

	// private void getChoicesBufferedReader(String filename) throws IOException {
	// 	try {
	// 		BufferedReader fileReader = new BufferedReader(new FileReader(filename));
	// 		String line = fileReader.readLine();
	// 		numOptions = Integer.parseInt(line);
	// 		options = new String[numOptions];
	// 		line = fileReader.readLine();
	// 		int i = 0;
	// 		while (line != null) {
	// 			options[i] = line.trim();
	// 			line = fileReader.readLine();
	// 			i++;
	// 		}
	// 		fileReader.close();
	// 		secretWord = getSecretWordChoice();
	// 	} catch (FileNotFoundException e) {
	// 		secretWord = getSecretWord();
	// 	} catch (IOException f) {
	// 		secretWord = getSecretWord();
	// 	}
	// }

	private void getChoicesScanner(String filename) throws IOException {
		try {
			Scanner fileReader = new Scanner(new File(filename));
			numOptions = fileReader.nextInt();
			options = new String[numOptions];
			int i = 0;
			while (fileReader.hasNext()) {
				options[i] = fileReader.next();
				i++;
			}
			fileReader.close();
			secretWord = getSecretWordChoice();
		} catch (FileNotFoundException e) {
			secretWord = getSecretWord();
		}
	}
	
	public String getPreviousGuesses() {
		return previousGuesses.toString();
	} // getPreviousGuesses()
	
	public String getCurrentWord() {
		return currentWord.toString();
	} // getCurrentWord()
	
	private String getSecretWord() {
		int num = (int)(Math.random()*10);
		switch (num) {
			case 0: return "SOFTWARE";
			case 1: return "SOLUTION";
			case 2: return "CONSTANT";
			case 3: return "COMPILER";
			case 4: return "ABSTRACT";
			case 5: return "ABNORMAL";
			case 6: return "ARGUMENT";
			case 7: return "QUESTION";
			case 8: return "UTILIZES";
			case 9: return "VARIABLE";
			default: return "MISTAKES";
		} //switch
	} // getSecretWord()

	private String getSecretWordChoice() {
		int num = (int)(Math.random()*options.length);
		return options[num];
	}
	
	private boolean guessLetter(char letter) {
		previousGuesses.append(letter);
		if (secretWord.indexOf(letter) == -1)
			return false; // letter is not in secretWord
		else {
			for (int k = 0; k < secretWord.length(); k++) {
				if (secretWord.charAt(k) == letter) {
					if (currentWord.charAt(k) == letter)
						return false;                   // already guessed
					currentWord.setCharAt(k,letter);
					unguessedLetters--;                 //one less to find
				} //if
			} //for
			return true;
		} //else
	} //guessLetter()

	public String getRules() {      // Overridden from TwoPlayerGame
		return "\n*** The Rules of Word Guess ***\n" +
		"(1) The game generates a secret word.\n" +
		"(2) Two players alternate taking moves.\n" +
		"(3) A move consists of guessing a letter in the word.\n" +
		"(4) A player continues guessing until a letter is wrong.\n" +
		"(5) The game is over when all letters of the word are guessed\n" +
		"(6) The player guessing the last letter of the word wins.\n";
	} //getRules()
	
	public boolean gameOver() {   // From TwoPlayerGame
		return (unguessedLetters <= 0);
	} // gameOver()
	
	public String getWinner() {  // From TwoPlayerGame
		if (gameOver())
			return "Player " + getPlayer();
		else 
			return "The game is not over.";
	} // getWinner()
	
	public String reportGameState() {
		if (!gameOver())
			return "\nCurrent word " + currentWord.toString() + " Previous guesses "
				+ previousGuesses + "\nPlayer " + getPlayer() + " guesses next.";
		else
			return "\nThe game is now over! The secret word is " + secretWord
			+ "\n" + getWinner() + " has won!\n";
	} // reportGameState()
	
	public String getGamePrompt() {    // From CLUIPlayableGame
		return "\nGuess a letter that you think is in the secret word: ";
	} // getGamePrompt()
	
	public String move(String s) {
		char letter = s.toUpperCase().charAt(0);
		if (guessLetter(letter)) {   //if correct
			return "Yes, the letter " + letter +
				" IS in the secret word\n";
		} else {
			changePlayer();
			return "Sorry, " + letter + " is NOT a " +
					"new letter in the secret word\n";
		}
	} // move()
	
	public void play(UserInterface ui) {  // From CLUIPlayableGame
		ui.report(getRules());
		if (computer1 != null)
			ui.report("\nPlayer 1 is a " + computer1.toString());
		if (computer2 != null)
			ui.report("\nPlayer 2 is a " + computer2.toString());
		while(!gameOver()) {
			IPlayer computer = null;       // Assume no computers playing
			ui.report(reportGameState());
			switch (getPlayer()) {
				case PLAYER_ONE:             // Player 1's turn
					computer = computer1;
					break;
				case PLAYER_TWO:             // Player 2's turn
					computer = computer2;
					break;
			} // cases
			if (computer != null) {      // If computer's turn
				ui.report(move(computer.makeAMove("")));
			} else {                     // otherwise, user's turn
				ui.prompt(getGamePrompt());
				ui.report(move(ui.getUserInput()));
			}
		} // while
		ui.report(reportGameState());  // The game is now over
	} //play()
} //WordGuess class

class WordGuesser implements IPlayer {
	private WordGuess game;

	public WordGuesser (WordGuess game) {
		this.game = game;
	}

	public String makeAMove(String prompt)  {
		String usedLetters = game.getPreviousGuesses();
		char letter;
		do {  // Pick one of 26 letters
			letter = (char)('A' + (int)(Math.random() * 26));
		} while (usedLetters.indexOf(letter) != -1);
		return "" + letter;
	}

	public String toString() { // returns 'NimPlayerBad'
		String className = this.getClass().toString();
		return className.substring(5);
	}
} // WordGuesser

public class WordGuessProgram {
	public static void main(String args[]) {
		KeyboardReader kb = new KeyboardReader();
		WordGuess game = new WordGuess();
		kb.prompt("How many computers are playing, 0, 1, or 2? ");
		int m = kb.getKeyboardInteger();
		for (int k = 0; k < m; k++) {
			// IPlayer computer = new WordGuessExpert(game);
			IPlayer computer = new WordGuesser(game);
			game.addComputerPlayer(computer);
		}
		// game.setNComputers(m);
		game.play(kb);
	} // main()
}
