package game;

import dto.Board;
import dto.Cell;
import dto.Player;

import java.util.List;

public class TicTacToeGame {

    private final Board board;
    private final List<Player> players;
    private int currPlayerIdx;

    public TicTacToeGame(Board board, List<Player> players) {
        this.board = board;
        this.players = players;
        this.currPlayerIdx = 0; // assuming here one player at least will be there
    }

    public void play() {

        do {

            Player currentPlayer = players.get(currPlayerIdx);
            // take next move from player
            Cell cell = currentPlayer.nextMove(board);

            try {

                // valid if it's correct
                if(!board.isValidMove(cell)) {
                    throw new IllegalArgumentException("Invalid Move, Please Try Again!");
                }

                // make the move
                board.updateMove(cell);

                // check if he has won
                boolean hasWon = board.isWinner(currentPlayer.getSymbol());
                if(hasWon) {
                    System.out.println("Congrats, " + currentPlayer.getName() + " has won the game!");
                    break;
                }

                // go to the next player
                currPlayerIdx = (currPlayerIdx + 1) % players.size();

            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }

        } while(!board.isFull()); // game continues till someone win or board is full
    }
}
