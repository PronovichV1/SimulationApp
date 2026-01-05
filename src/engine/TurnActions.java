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
        pathToFoodForAllHerbivores(worldMap);
        pathToFoodForAllPredators(worldMap);
    }

    public void makeMove(WorldMap worldMap) {

        List<Creature> creatureList = worldMap.getAllCreaturesFromTheMap();
        for (Creature creature: creatureList){
          /// If the creature alive, take a turn.
            if (creature.getHitPoints() > 0){
                creature.takeTurn(worldMap);
                creature.setHitPoints(creature.getHitPoints() - 1);
            }
            /// if creature was dead two rounds, make the creature into a grass
                if (creature.getHitPoints() < 1){
                    creature.setDeadTime(creature.getDeadTime() + 1);
                    if (creature.canDecomposite()){
                        int currentPosition = creature.getCurrentPosition();
                        worldMap.getWorldMap().put(currentPosition, new Grass());
                    }
            }
      }
    }
    private void pathToFoodForAllPredators(WorldMap worldMap) {
        /// Searching a map and find all Predators and collect them into List.
        /// Iterating list and goes through all  Predators and call for each of them BFS.
       worldMap.getWorldMap().entrySet().stream()
               .filter(e -> e.getValue() instanceof Predator)
               .forEach(e-> {
                   int startCell = e.getKey();
                   Creature creature = (Creature) e.getValue();
                   ArrayDeque<Integer> path = searchingStrategy.findPath(worldMap, e.getKey(), Herbivore.class);

                   if (path.isEmpty()){
                       path = buildFallBackPath(worldMap, startCell);
                   }
                   creature.setPathToFood(path);

                   System.out.println("Path for creature: " + creature.getCurrentPosition());
                   path.stream().forEach(System.out::println);
               });
    }

    private void pathToFoodForAllHerbivores(WorldMap worldMap) {
        /// Searching a map and find all Grass, collect it into a List.
        /// Iterating through a list and goes through all Herbivores. For each Herbivore we call BFS.
        worldMap.getWorldMap().entrySet().stream()
                .filter(e -> e.getValue() instanceof Herbivore)
                .forEach(e-> {
                    int startCell = e.getKey();
                    Creature creature = (Creature) e.getValue();
                    ArrayDeque<Integer> path = searchingStrategy.findPath(worldMap, e.getKey(), Grass.class);

                    if (path.isEmpty()){
                        path = buildFallBackPath(worldMap, startCell);
                    }
                    creature.setPathToFood(path);
                    System.out.println("Path for creature: " + creature.getCurrentPosition());
                    path.stream().forEach(System.out::println);
                });
    }

    private ArrayDeque<Integer> buildFallBackPath(WorldMap worldMap, int startCell) {
        ArrayDeque<Integer> fallBack = new ArrayDeque<>();
        Integer next = findAnyFreeNeighbor(worldMap, startCell);
        if (next != null){
            fallBack.add(next);
        }
        return fallBack;
    }

    private Integer findAnyFreeNeighbor(WorldMap worldMap, int startCell) {
       List<Integer> listOfAllNeighbors = worldMap.getNeighbors(startCell);
       for (Integer next: listOfAllNeighbors){
           if (worldMap.getCell(next) != null) continue;
           return next;
       }
       return null;
    }

     }

