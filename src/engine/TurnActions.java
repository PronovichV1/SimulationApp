package engine;

import behavioral.BfsSearchingStrategy;
import model.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class TurnActions {
    private final Simulation simulation;
    private final BfsSearchingStrategy searchingStrategy = new BfsSearchingStrategy();

    public TurnActions(Simulation simulation) {
        this.simulation = simulation;
    }

    public void checkPathToFood(WorldMap worldMap){
        /// BFS implementation
        pathToFoodForAllHerbivores(worldMap);
        pathToFoodForAllPredators(worldMap);

    }

    private void pathToFoodForAllPredators(WorldMap worldMap) {
        /// Searching a map and find all Predators and collect them into List.
        /// Iterating list and goes through all  Predators and call for each of them BFS.
       worldMap.getWorldMap().entrySet().stream()
               .filter(e -> e.getValue() instanceof Predator)
               .forEach(e-> {
                   Creature creature = (Creature) e.getValue();
                   creature.setPathToFood(searchingStrategy.findPath(worldMap, e.getKey(), Herbivore.class));
               });
    }

    private void pathToFoodForAllHerbivores(WorldMap worldMap) {
        /// Searching a map and find all Grass, collect it into a List.
        /// Iterating through a list and goes through all Herbivores. For each Herbivore we call BFS.
        worldMap.getWorldMap().entrySet().stream()
                .filter(e -> e.getValue() instanceof Herbivore)
                .forEach(e-> {
                    Creature creature = (Creature) e.getValue();
                    creature.setPathToFood(searchingStrategy.findPath(worldMap, e.getKey(), Grass.class));
                });
    }

    public void attackPray(WorldMap worldMap){}
     public void eatGrass(WorldMap worldMap){}
     public void makeMove(WorldMap worldMap){}
}
