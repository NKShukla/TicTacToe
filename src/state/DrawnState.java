package state;

import dto.Player;
import game.GameContext;

public class DrawnState implements GameState {

    public void next(GameContext context, Player player, boolean hasWon, boolean hasDrawn) {
        // no next state
    }

    public boolean isGameOver() {
        return true;
    }
}
