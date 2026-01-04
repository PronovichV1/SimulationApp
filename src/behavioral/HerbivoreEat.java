package behavioral;

import model.Creature;
import model.Entity;
import model.Grass;
import model.WorldMap;

public class HerbivoreEat implements EatStrategy{

    @Override
    public void eat(Creature creature, WorldMap worldMap) {
        if (creature.getCanAct() == false) return;
        int moveRange = creature.getSpeed();
        int currentPosition = creature.getCurrentPosition();

        for (int i = 0; i < moveRange; i++) {

            Integer nextCell = creature.getPathToFood().peek();

            Entity target = worldMap.getCell(nextCell);
            if (nextCell == null) break;
            if (target instanceof Creature){
                return;
            }
            if (worldMap.getCell(nextCell) instanceof Grass){

                worldMap.getWorldMap().remove(currentPosition);
                worldMap.getWorldMap().put(nextCell, creature);

                creature.heal(2);
                creature.getPathToFood().poll();
                creature.setCurrentPosition(nextCell);


                creature.spentAction();
                return;
            }
        }
    }
}
