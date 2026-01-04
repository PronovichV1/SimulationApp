package behavioral;

import model.Creature;
import model.Grass;
import model.Herbivore;
import model.WorldMap;

public class PredatorMove implements MoveStrategy{
    @Override
    public void move(Creature creature, WorldMap worldMap) {
        /// If the creature cannot act or path to food is empty we will exit from this method.
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;


        Integer currentPosition = null;
        if (worldMap.getWorldMap().containsValue(creature)) currentPosition = creature.getCurrentPosition();
        if (currentPosition == null) return;

        int speed = creature.getSpeed();
        for (int i = 0; i < speed; i++) {
            Integer nextCell = creature.getPathToFood().poll();
            if (nextCell == null) break;
            if (worldMap.getCell(nextCell) instanceof Herbivore) break;
            if (worldMap.getCell(nextCell) instanceof Grass) break;


            worldMap.getWorldMap().remove(currentPosition);
            worldMap.getWorldMap().put(nextCell, creature);
            creature.setCurrentPosition(nextCell);

            currentPosition = nextCell;
        }
        creature.spentAction();
    }
}
