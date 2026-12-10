package strategy;

import dto.Board;
import dto.Cell;
import enums.Symbol;

import java.util.Scanner;

public class HumanMovementStrategy implements MovementStrategy {

    private final Scanner scanner;

    public HumanMovementStrategy(Scanner scanner) {
        this.scanner = scanner;
    }

    public Cell nextMove(Board board, Symbol symbol) {
        System.out.print("Please enter valid row and col : ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        return new Cell(row, col, symbol);
    }
}
