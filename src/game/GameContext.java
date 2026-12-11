package game;

import dto.Player;
import state.GameState;
import state.InProgressState;

public class GameContext {

    private GameState currentState;

    public GameContext() {
        this.currentState = new InProgressState();
    }

    public GameState getCurrentState() {
        return currentState;
    }


    public void setCurrentState(GameState currentState) {
        this.currentState = currentState;
    }

    public void next(Player player, boolean hasWon, boolean hasDrawn) {
        this.currentState.next(this, player, hasWon, hasDrawn);
    }

    public boolean isGameOver() {
        return this.currentState.isGameOver();
    }
}
