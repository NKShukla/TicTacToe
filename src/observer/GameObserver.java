package observer;

import dto.Cell;
import enums.Symbol;
import state.GameState;

public interface GameObserver {

    public void onMoveMade(Cell cell);

    public void onGameOver(GameState state);

}
