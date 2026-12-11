package factory;

import dto.Player;
import enums.Symbol;
import strategy.MovementStrategy;

public interface PlayerFactory {

    Player createPlayer(String name, Symbol symbol, MovementStrategy strategy);
}
