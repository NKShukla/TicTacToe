package dto;

import enums.Symbol;
import strategy.MovementStrategy;

public class Player {

    private final String name;
    private final Symbol symbol;
    private MovementStrategy movementStrategy;

    public Player(String name, Symbol symbol, MovementStrategy movementStrategy) {
        this.name = name;
        this.symbol = symbol;
        this.movementStrategy = movementStrategy;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public MovementStrategy getMovementStrategy() {
        return movementStrategy;
    }

    public void setMovementStrategy(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public Cell nextMove(Board board) {
        return this.movementStrategy.nextMove(board, this.symbol);
    }
}
