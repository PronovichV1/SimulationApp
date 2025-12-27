package behavioral;

import model.Creature;
import model.WorldMap;

public interface AttackStrategy {
    void attack(Creature creature, WorldMap worldMap);
}
