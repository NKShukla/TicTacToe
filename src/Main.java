import dto.Board;
import dto.Player;
import enums.Symbol;
import factory.NormalPlayerFactory;
import game.TicTacToeGame;
import observer.ConsoleObserver;
import strategy.HumanMovementStrategy;


void main() {

    Scanner scanner = new Scanner(System.in);

    NormalPlayerFactory playerFactory = new NormalPlayerFactory();
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Player player1 = playerFactory.createPlayer("Naval", Symbol.X, new HumanMovementStrategy(scanner));
    Player player2 = playerFactory.createPlayer("Palak", Symbol.O, new HumanMovementStrategy(scanner));
    Board board = new Board(3, 3);

    TicTacToeGame game = new TicTacToeGame(board, List.of(player1, player2));
    game.addObservers(new ConsoleObserver());

    game.play();
}
