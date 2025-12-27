package behavioral;

import model.Creature;
import model.WorldMap;

public interface EatStrategy {
     void eat(Creature creature, WorldMap worldMap);
}
