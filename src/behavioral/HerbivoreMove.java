package behavioral;

import model.Creature;
import model.Grass;
import model.Herbivore;
import model.WorldMap;

import java.util.ArrayDeque;

public class HerbivoreMove implements MoveStrategy{
    @Override
    public void move(Creature creature, WorldMap worldMap) {
        if (creature.getCanAct() == false) return;

        int speedOfTheCreature = creature.getSpeed();
        int startPosition = creature.getPathToFood().getFirst();
        int currentPosition = creature.getPathToFood().getFirst();

        for (int i = 0; i < speedOfTheCreature; i++) {
            Integer nextCell = creature.getPathToFood().peek();
            if (nextCell == null) break;
            if (worldMap.getCell(nextCell) instanceof Grass){
                break;
            }
            worldMap.getWorldMap().put(currentPosition, null);
            worldMap.getWorldMap().put(nextCell,creature);
            creature.getPathToFood().poll();
            currentPosition = nextCell;
        }
        if (startPosition != creature.getPathToFood().getFirst()){
            creature.spentAction();
        }

    }
}
