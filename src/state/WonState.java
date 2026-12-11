package state;

import dto.Player;
import game.GameContext;

public class WonState implements GameState {

    private final Player winner;

    WonState(Player player) {
        this.winner = player;
    }

    public Player getWinner() {
        return winner;
    }

    public void next(GameContext context, Player player, boolean hasWon, boolean hasDrawn) {
        // no next state
    }

    public boolean isGameOver() {
        return true;
    }
}
