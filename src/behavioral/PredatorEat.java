package behavioral;

import model.*;

public class PredatorEat implements EatStrategy {
    @Override
    public void eat(Creature creature, WorldMap worldMap) {
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;
        int moveRange = creature.getSpeed();
        int currentPosition = creature.getCurrentPosition();

        for (int i = 0; i < moveRange; i++) {

            Integer nextCell = creature.getPathToFood().peek();
            if (nextCell == null) break;
            if (!(worldMap.getCell(nextCell) instanceof Herbivore)) continue;
            if (((Herbivore)worldMap.getCell(nextCell)).getHitPoints() > 0) break;

            worldMap.getWorldMap().remove(currentPosition);
            worldMap.getWorldMap().put(nextCell, creature);

            creature.heal(4);
            creature.getPathToFood().poll();
            creature.setCurrentPosition(nextCell);

            creature.spentAction();
            break;
        }
    }
}
