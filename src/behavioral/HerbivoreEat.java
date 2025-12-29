package behavioral;

import model.Creature;
import model.Grass;
import model.Herbivore;
import model.WorldMap;

public class HerbivoreEat implements EatStrategy{

    @Override
    public void eat(Creature creature, WorldMap worldMap) {
        if (creature.getCanAct() == false) return;
        int moveRange = creature.getSpeed();
        int currentPosition = creature.getPathToFood().getFirst();

        for (int i = 0; i < moveRange; i++) {

            Integer nextCell = ((Herbivore)creature).getPathToFood().peek();
            if (nextCell == null) break;
            if (worldMap.getCell(nextCell) instanceof Grass){

                worldMap.getWorldMap().put(currentPosition, null);
                worldMap.getWorldMap().put(nextCell, creature);
                creature.heal(2);
                creature.getPathToFood().poll();
                creature.spentAction();
                break;
            }
        }
    }
}
