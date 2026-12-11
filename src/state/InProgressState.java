package state;

import dto.Player;
import game.GameContext;

public class InProgressState implements GameState {

    public void next(GameContext context, Player player, boolean hasWon, boolean hasDrawn) {
        if(hasWon) {
            context.setCurrentState(new WonState(player));
        } else if(hasDrawn) {
            context.setCurrentState(new DrawnState());
        }
    }

    public boolean isGameOver() {
        return false;
    }
}
