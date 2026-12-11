package game;

import dto.Board;
import dto.Cell;
import dto.Player;
import observer.GameObserver;
import state.WonState;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeGame {

    private final Board board;
    private final List<Player> players;
    private int currPlayerIdx;
    private final GameContext context;
    private List<GameObserver> observers;

    public TicTacToeGame(Board board, List<Player> players) {
        this.board = board;
        this.players = players;
        this.currPlayerIdx = 0; // assuming here one player at least will be there
        this.context = new GameContext();
        observers = new ArrayList<>();
    }

    public void play() {

        do {

            // print the grid now
            board.printGrid();

            Player currentPlayer = players.get(currPlayerIdx);
            System.out.println(currentPlayer.getName() + " is taking the turn");
            // take next move from player
            Cell cell = currentPlayer.nextMove(board);

            try {

                // valid if it's correct
                if(!board.isValidMove(cell)) {
                    throw new IllegalArgumentException("Invalid Move, Please Try Again!");
                }

                // make the move
                board.updateMove(cell);
                notifyMoveMade(cell);

                // check if he has won
                boolean hasWon = board.isWinner(currentPlayer.getSymbol());
                boolean hasDrawn = board.isFull();
                context.next(currentPlayer, hasWon, hasDrawn);

                // go to the next player
                currPlayerIdx = (currPlayerIdx + 1) % players.size();

            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }

        } while(!context.isGameOver()); // game continues till the current state is the last state

        notifyGameOver();

    }

    public void addObservers(GameObserver observer) {
        observers.add(observer);
    }

    public void notifyMoveMade(Cell cell) {
        for(GameObserver observer: observers) {
            observer.onMoveMade(cell);
        }
    }

    public void notifyGameOver() {
        for(GameObserver observer: observers) {
            observer.onGameOver(context.getCurrentState());
        }
    }
}
