package engine;

import model.*;
import utils.Utils;

import java.util.HashSet;
import java.util.List;

public class InitActions {
    private final Simulation simulation;
    private int grassSpawnQty;
    private int rockSpawnQty;
    private int treesSpawnQty;
    private int herbivoreSpawnQty;
    private int predatorSpawnQty;

    public InitActions(Simulation simulation) {
        this.simulation = simulation;
        grassSpawnQty = simulation.getGrassSpawnQty();
        rockSpawnQty = simulation.getRockSpawnQty();
        treesSpawnQty = simulation.getTreeSpawnQty();
        herbivoreSpawnQty = simulation.getHerbivoreSpawnQty();
        predatorSpawnQty = simulation.getPredatorSpawnQty();
    }
    public void addAllObjectsTo(WorldMap worldMap) {
        /// Add random bath of qty
        addGrassToMap(worldMap, grassSpawnQty);
        addTreeToMap(worldMap, treesSpawnQty);
        addRockToMap(worldMap, rockSpawnQty);

    }

    public void addGrassToMap(WorldMap worldMap,int grassSpawnQty) {
        List<Integer> indexesForGrass = Utils.getRandomListOfIndexesForEntities(worldMap.getWorldMap(),grassSpawnQty);
        indexesForGrass.stream().forEach(e -> worldMap.setEntity(e, new Grass()));
    }

    private void addTreeToMap(WorldMap worldMap,int treesSpawnQty) {
        List<Integer> indexesForTree = Utils.getRandomListOfIndexesForEntities(worldMap.getWorldMap(),treesSpawnQty);
        indexesForTree.stream().forEach(e -> worldMap.setEntity(e, new Tree()));
    }

    private void addRockToMap(WorldMap worldMap,int rockSpawnQty) {
        List<Integer> indexesForRock = Utils.getRandomListOfIndexesForEntities(worldMap.getWorldMap(),rockSpawnQty);
        indexesForRock.stream().forEach(e -> worldMap.setEntity(e, new Rock()));
    }

    public void addAllCreatureTo(WorldMap worldMap){
        addHerbivoreToMap(worldMap, herbivoreSpawnQty);
        addPredatorToMap(worldMap, predatorSpawnQty);
    }

    private void addPredatorToMap(WorldMap worldMap, int  predatorSpawnQty) {
        CreatureFactory creatureFactory = new CreatureFactory();
        List<Integer> indexesForPredator = Utils.getRandomListOfIndexesForEntities(worldMap.getWorldMap(),predatorSpawnQty);
        indexesForPredator.stream().forEach((e) -> {
            worldMap.setEntity(e, creatureFactory.createPredator(simulation));
            ((Creature) worldMap.getCell(e)).setCurrentPosition(e);
        });
    }

    private void addHerbivoreToMap(WorldMap worldMap, int  herbivoreSpawnQty) {
        CreatureFactory creatureFactory = new CreatureFactory();
        List<Integer> indexesForHerbivore = Utils.getRandomListOfIndexesForEntities(worldMap.getWorldMap(),herbivoreSpawnQty);
        indexesForHerbivore.stream().forEach((e) -> {
            worldMap.setEntity(e, creatureFactory.createHerbivore(simulation));
            ((Creature) worldMap.getCell(e)).setCurrentPosition(e);
        });

    }



}
