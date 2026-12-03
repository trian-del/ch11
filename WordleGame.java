
public class WordleGame {

    private String secret;
    private int guesses = 6;
    private boolean isSolved;

    public WordleGame(String secret) {
        this.secret = secret;
    }

    public int getGuessesLeft() {
        return guesses;
    }

    public boolean isSolved() {
        return isSolved;
    }

    public boolean isOver() {
        return guesses == 0 || isSolved;
    }

    String guess(String word) {
        String r = "";
        if (isOver()) {
            return "GAME OVER";
        } else {
            guesses--;
            for (int i = 0; i < secret.length(); i++) {
                if (word.charAt(i) == secret.charAt(i)) {
                    r += 'G';
                } else if (secret.indexOf(word.charAt(i)) != -1) {
                    r += 'Y';
                } else {
                    r += '-';
                }
            }
            if (word.equals(secret)) {
                isSolved = true;
            }
        }
        return r;
    }

}
