
import java.util.Random;
import java.util.Scanner;

public class PlayWordle {

    public static void main(String args[]) {
        Random r = new Random();
        Scanner s = new Scanner(System.in);
        String[] words = {"APPLE", "BREAD", "CRANE", "DREAM", "EARTH",
            "FLAME", "GRAPE", "HOUSE", "IMAGE", "JUICE",
            "KNIFE", "LEMON", "MOUSE", "NIGHT", "OCEAN",
            "PLANT", "QUEEN", "ROBOT", "STONE", "TRAIN",
            "WATER", "YOUTH", "ZEBRA", "BLINK", "CLOUD",
            "DANCE", "EAGLE", "FROST", "GHOST", "HEART",
            "IVORY", "JOKER", "LIGHT", "MANGO", "NOBLE",
            "OLIVE", "PEACH", "QUICK", "RIVER", "SHEEP",
            "TIGER", "UNITY", "VIVID", "WORLD", "XENON",
            "YEAST", "ABOVE", "BRAVE", "CHARM", "DRIVE",
            "ELBOW", "FAITH", "GIANT", "HAPPY", "IDEAL",
            "LASER", "MAGIC", "NOVEL", "POWER", "SOLAR",
            "TRUST"};

        for (;;) {
            WordleGame game = new WordleGame(words[r.nextInt(0, words.length + 1)]);
            for (;;) {
                String guess = s.nextLine().toUpperCase();
                if (guess.length() > 5 || guess.length() < 5) {
                    System.out.println("Input a 5 letter word");
                } else {
                    System.out.println(game.guess(guess.toUpperCase()));
                }
                if (game.isOver()) {
                    System.out.println("game over");
                    break;
                }
            }
        }
    }
}
