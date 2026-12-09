public class WordleGame {
    private String secret;
    private int guessesLeft;
    private boolean solved;

    public WordleGame(String secret) {
        this.secret = secret.toUpperCase();
        this.guessesLeft = 6;
        this.solved = false;
    }

    public int getGuessesLeft() {
        return guessesLeft;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean isOver() {
        return solved || guessesLeft == 0;
    }

    public String guess(String guess) {
        if (isOver()) {
            return "GAME OVER";
        }

        guess = guess.toUpperCase();
        guessesLeft--;

        if (guess.equals(secret)) {
            solved = true;
        }

        char[] result = new char[5];
        boolean[] secretUsed = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secret.charAt(i)) {
                result[i] = 'G';
                secretUsed[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (result[i] == 'G') {
                continue;
            }

            boolean found = false;
            for (int j = 0; j < 5; j++) {
                if (!secretUsed[j] && guess.charAt(i) == secret.charAt(j)) {
                    found = true;
                    secretUsed[j] = true;
                    break;
                }
            }

            result[i] = found ? 'Y' : '-';
        }

        return new String(result);
    }
}
