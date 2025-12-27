package behavioral;

import model.Creature;
import model.WorldMap;

public interface MoveStrategy {
     void move(Creature creature, WorldMap worldMap);
}
