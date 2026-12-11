package dto;

import enums.Symbol;

public class Board {

    private Cell[][] grid;

    public Board(Cell[][] grid) {
        this.grid = grid;

        int m = grid.length;
        int n = grid[0].length;
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                grid[i][j] = new Cell(i, j);
            }
        }
    }

    public Board(int m, int n) {
        this(new Cell[m][n]);
    }

    public Cell[][] getGrid() {
        return grid;
    }

    public boolean isValidMove(Cell cell) {
        int m = grid.length;
        int n = grid[0].length;

        int row = cell.getRow();
        int col = cell.getCol();
        Symbol symbol = cell.getSymbol();
        if(row < 0 || row >= m || col < 0 || col >= n) {
            // invalid cell
            return false;
        }

        // already occupied and valid symbol
        return grid[row][col].getSymbol() == Symbol.EMPTY && symbol != Symbol.EMPTY;
    }

    public void updateMove(Cell cell) {

        // check if move is valid
        if(isValidMove(cell)) { // can be removed as well, since it is called after valid move check
            int row = cell.getRow();
            int col = cell.getCol();
            Symbol symbol = cell.getSymbol();

            grid[row][col].setSymbol(symbol);
        }

    }

    public boolean isWinner(Symbol symbol) {

        int m = grid.length;
        int n = grid[0].length;

        // all rows check
        for(int i = 0; i < m; i++) {

            boolean isSame = true;
            for(int j = 0; j < n; j++) {
                if(grid[i][j].getSymbol() != symbol) {
                    isSame = false;
                    break;
                }
            }

            if(isSame) {
                return true;
            }
        }

        // all col check
        for(int j = 0; j < n; j++) {

            boolean isSame = true;
            for(int i = 0; i < m; i++) {
                if(grid[i][j].getSymbol() != symbol) {
                    isSame = false;
                    break;
                }
            }

            if(isSame) {
                return true;
            }
        }

        // first diagonal check
        boolean isSame = true;
        for(int i = 0; i < m; i++) {

            if (grid[i][i].getSymbol() != symbol) {
                isSame = false;
                break;
            }
        }
        if(isSame) {
            return true;
        }

        // second diagonal check
        isSame = true;
        for(int i = 0; i < m; i++) {

            if (grid[i][n-i-1].getSymbol() != symbol) {
                isSame = false;
                break;
            }
        }
        if(isSame) {
            return true;
        }

        return false;
    }

    public boolean isFull() {

        int m = grid.length;
        int n = grid[0].length;

        // all rows check
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j].getSymbol() == Symbol.EMPTY) {
                    return false;
                }
            }
        }

        return true;
    }

    public void printGrid() {

        int m = grid.length;
        int n = grid[0].length;

        // all rows check
        for(int i = 0; i < m; i++) {
            System.out.print("[");
            for(int j = 0; j < n; j++) {
                System.out.print(" " + grid[i][j].getSymbol().getDisplayValue());
            }
            System.out.println("]");
        }

    }
}
