package strategy;

import dto.Board;
import dto.Cell;
import enums.Symbol;

public interface MovementStrategy {

    public Cell nextMove(Board board, Symbol symbol);
}
