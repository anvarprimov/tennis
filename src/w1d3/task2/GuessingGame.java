package w1d3.task2;

import java.util.Random;

public class GuessingGame {
    private int answer;
    private Random generator;
    private boolean gameOver;
    private int differential;
    private int max;
    private int maxGuessesAllowed;
    private int numGuessesTaken;

    public GuessingGame() {
        this.max = 0;
        this.generator = new Random();
    }

    public GuessingGame(int max) {
        this.generator = new Random();
        setMax(max);
    }

    public void newGame(int maxGuessesAllowed) {
        this.maxGuessesAllowed = maxGuessesAllowed;
        this.answer = generator.nextInt(max + 1);
        this.gameOver = false;
        this.differential = max;
        this.numGuessesTaken = 0;
    }

    public String guess(int userGuess) {
        if (gameOver) return "Game is over.";

        if (userGuess < 0 || userGuess > max) {
            return "Guess out of range. Must be between 0 and " + max;
        }

        numGuessesTaken++;

        int currentDiff = Math.abs(answer - userGuess);
        String result = "";

        if (userGuess > answer) result = "Too High";
        else if (userGuess < answer) result = "Too Low";
        else {
            gameOver = true;
            return "Congratulations!";
        }

        if (currentDiff < differential) {
            result += " | Getting Warmer";
        } else if (currentDiff > differential) {
            result += " | Getting Colder";
        }

        differential = currentDiff;

        if (numGuessesTaken >= maxGuessesAllowed) {
            gameOver = true;
            result += " | Game Over!";
        }

        return result;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getMax() {
        return max;
    }
}