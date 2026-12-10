package dto;

import enums.Symbol;

public class Cell {

    private int row;
    private int col;
    private Symbol symbol;

    public Cell(int row, int col, Symbol symbol) {
        this.row = row;
        this.col = col;
        this.symbol = symbol;
    }

    public Cell(int row, int col) {
        this(row, col, Symbol.EMPTY);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
}
