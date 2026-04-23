package w1d3.task2;
import java.util.Scanner;

public class GuessingGameTester {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Welcome to the Guessing Game");

            System.out.print("Enter max number: ");
            int max = scanner.nextInt();

            GuessingGame game = new GuessingGame(max);

            System.out.print("Enter max guesses allowed: ");
            int maxGuesses = scanner.nextInt();

            game.newGame(maxGuesses);

            while (!game.isGameOver()) {
                System.out.print("Enter your guess (0-" + max + "): ");
                int guess = scanner.nextInt();

                String result = game.guess(guess);
                System.out.println(result);
            }

            System.out.print("Play again? (Y/N): ");
            String choice = scanner.next();

            if (!choice.equalsIgnoreCase("Y")) break;
        }

        scanner.close();
    }
}