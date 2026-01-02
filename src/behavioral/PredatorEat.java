package behavioral;

import model.*;

public class PredatorEat implements EatStrategy {
    @Override
    public void eat(Creature creature, WorldMap worldMap) {
        if(creature.getCanAct() == false) return;

        int moveRange = creature.getSpeed();
        int currentPosition = creature.getPathToFood().getFirst();

        for (int i = 0; i < moveRange; i++) {
            Integer nextCell = creature.getPathToFood().peek();
            if (nextCell == null) break;
            if (!(worldMap.getCell(nextCell) instanceof Herbivore herbivore)) continue;
            if (herbivore.getHitPoints() > 0) break;

            worldMap.getWorldMap().put(currentPosition, null);
            worldMap.getWorldMap().put(nextCell, creature);
            creature.heal(4);
            creature.getPathToFood().poll();
            creature.spentAction();
            break;

        }
    }
}
