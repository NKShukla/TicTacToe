package factory;

import dto.Player;
import enums.Symbol;
import strategy.MovementStrategy;

public class NormalPlayerFactory implements PlayerFactory {

    public Player createPlayer(String name, Symbol symbol, MovementStrategy strategy) {
        return new Player(name, symbol, strategy);
    }
}
