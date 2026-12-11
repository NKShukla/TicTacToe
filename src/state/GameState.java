package state;

import dto.Player;
import game.GameContext;

public interface GameState {

    public void next(GameContext context, Player player, boolean hasWon, boolean hasDrawn);

    public boolean isGameOver();
}
