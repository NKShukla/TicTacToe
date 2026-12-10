import dto.Board;
import dto.Player;
import enums.Symbol;
import game.TicTacToeGame;
import strategy.HumanMovementStrategy;


void main() {

    Scanner scanner = new Scanner(System.in);
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Player player1 = new Player("Naval", Symbol.X, new HumanMovementStrategy(scanner));
    Player player2 = new Player("Palak", Symbol.O, new HumanMovementStrategy(scanner));
    Board board = new Board(3, 3);

    TicTacToeGame game = new TicTacToeGame(board, List.of(player1, player2));
    game.play();
}
