import java.util.*;

public class Model {

    public static final int MAX_GUESS = 100;
    public static final int MIN_GUESS = 1;

    public enum GameStatus {
        IN_PROGRESS,
        FINISHED
    }

    public enum GuessStatus {
        HIGHER,
        LOWER,
        EQUAL
    }

    private GameStatus gameStatus;
    private GuessStatus guessStatus;
    private List<View> views;
    private int currentGuess;
    private int targetNumber;
    private static int attempts;

    public Model() {
        gameStatus = GameStatus.IN_PROGRESS;
        views = new ArrayList<>();
        attempts = 0;
        setNumber();
    }

    private void setNumber() {
        Random rand = new Random();
        targetNumber = rand.nextInt(MAX_GUESS) + MIN_GUESS;
    }

    public GameStatus getGameStatus() { return gameStatus; }
    public void updateGameStatus() {
        if (guessStatus == GuessStatus.EQUAL) {
            gameStatus = GameStatus.FINISHED;
        }
    }
    public GuessStatus getGuessStatus() { return guessStatus; }
    public static int getAttempts() { return attempts; }

    public void addView(View view) { views.add(view); }
    public void removeView(View view) { views.remove(view); }

    public void play(int guess) {
        attempts++;
        currentGuess = guess;

        if (currentGuess == targetNumber) {
            guessStatus = GuessStatus.EQUAL;
        } else if (currentGuess > targetNumber) {
            guessStatus = GuessStatus.LOWER;
        } else if (currentGuess < targetNumber) {
            guessStatus = GuessStatus.HIGHER;
        }
        updateGameStatus();

        for (View view : views) {
            view.handleStatusUpdate(guessStatus, gameStatus, currentGuess);
        }



    }
}
