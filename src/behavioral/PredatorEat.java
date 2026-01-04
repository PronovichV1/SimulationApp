package behavioral;

import model.*;

public class PredatorEat implements EatStrategy {
    @Override
    public void eat(Creature creature, WorldMap worldMap) {
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;
        int moveRange = creature.getSpeed();
        for (int i = 0; i < moveRange; i++) {
            Integer nextCell = creature.getPathToFood().peek();
            if (nextCell == null) break;
            Entity target = worldMap.getCell(nextCell);
            if (target == null) {
                moveStep(creature, nextCell, worldMap);
                continue;
            }
            if (target instanceof Herbivore) {
                if (((Herbivore) target).getHitPoints() < 1) {
                    moveStep(creature, nextCell, worldMap);
                    creature.heal(4);
                    creature.spentAction();
                    return;
                } else {
                    break;
                }
            }
            break;
        }
    }

    private void moveStep(Creature creature, Integer nextCell, WorldMap worldMap) {
        worldMap.getWorldMap().remove(creature.getCurrentPosition());
        worldMap.getWorldMap().put(nextCell, creature);
        creature.setCurrentPosition(nextCell);
        creature.getPathToFood().poll();
    }
}
