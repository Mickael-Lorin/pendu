import java.util.Random;
import java.util.Scanner;
import game.GuessGame;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Class of the entrypoint of the Guess GAme
 */
public class Main {
    /**
     * Entrypoint of the Guess Game. Contains the main algorithm.
     */
    public static void main(String[] args) {
        final var scanner =new Scanner(System.in);
        final var random = new Random();
        final var lifePoints = 10;
        final var words = "mario luigi toad yoshi peach bowser donkey-kong koopa goomba wario waluigi".split(" ");
        var wordToGuess = words[random.nextInt(words.length)];
        var game = new GuessGame(wordToGuess, lifePoints);

        System.out.println("Début du jeu !");

        while(true) {
            System.out.println(game);
            final var letter = scanLetter("Entrez une lettre ");

            game.guessLetter(letter);

            if (game.isLost()) {
                System.out.println("Vous avez perdu !");
            }
            if (game.isWon()) {
                System.out.println("Gagné !");
            }
            if(game.isWon() || game.isLost()) {
                System.out.println(game);
                var replayAnswer = scanLetter("Rejouer ? (y, Y, o, O)");
                if (replayAnswer == 'y' || replayAnswer == 'Y' || replayAnswer == 'o' || replayAnswer == 'O'){
                    wordToGuess = words[random.nextInt(words.length-1)];
                    game = new GuessGame(wordToGuess, lifePoints);
                }else {
                    break;
                }
            }
        }
    }
    private static char scanLetter(String question) {
        final var scanner = new Scanner(System.in);
        Character letter = null;
        do {
            System.out.println(question);
            var input = scanner.nextLine();
            if (input.length() == 1) {
                letter = input.charAt(0);
            }
        }while (letter == null);
        return letter;
    }
}