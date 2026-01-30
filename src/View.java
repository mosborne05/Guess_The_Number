public interface View {
    void handleStatusUpdate(Model.GuessStatus guessStatus, Model.GameStatus gameStatus, int guess);
}
