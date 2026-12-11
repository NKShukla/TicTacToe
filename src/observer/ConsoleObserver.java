package observer;

import dto.Cell;
import enums.Symbol;
import state.GameState;
import state.WonState;

public class ConsoleObserver implements GameObserver {

    public void onMoveMade(Cell cell) {
        int row = cell.getRow();
        int col = cell.getCol();
        Symbol symbol = cell.getSymbol();
        System.out.println("[" + row + "," + col + "] updated as " + symbol);
    }

    public void onGameOver(GameState state) {

        if(state instanceof WonState wonState) {
            System.out.println("Congrats!, the winner is " + wonState.getWinner().getName());
        } else {
            System.out.println("Sorry the match is drawn!");
        }

        System.out.println();
    }
}
