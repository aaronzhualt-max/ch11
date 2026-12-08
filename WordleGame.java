public class WordleGame {
	private String secret;
	private int GuessesLeft;
	private boolean Solved;
	public WordleGame(String secret) {
		this.secret = secret;
		this.GuessesLeft = 6;
		this.Solved = false;
	}
	
	public int getGuessesLeft() {
		return GuessesLeft;
	}
	
	public boolean isSolved() {
		return Solved;
	}
	
	public boolean isOver() {
		if (Solved == true || GuessesLeft == 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public String guess(String word) {
		String[] pattern = {"-", "-", "-", "-", "-"};
		if (isOver() == true) {
			return "GAME OVER";
		}
		for (int i = 0; i < word.length(); i++) {
			if (secret.charAt(i) == word.charAt(i)) {
				pattern[i] = "G";
			}
		}
		for (int i = 0; i < word.length() - 1; i++) {
			if (word.charAt(i) == word.charAt(i + 1) && ) {
				pattern[i] = "Y";
			}
		}
		GuessesLeft -= 1;
		if (word.equals(secret)) {
			Solved = true;
		}
		return pattern;
	}
}
