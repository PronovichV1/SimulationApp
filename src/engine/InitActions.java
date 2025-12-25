package engine;

import model.Grass;
import model.Rock;
import model.Tree;
import model.WorldMap;
import utils.Utils;

import java.util.HashSet;
import java.util.List;

public class InitActions {
    private final Simulation simulation;
    private int grassSpawnQty;
    private int rockSpawnQty;
    private int treesSpawnQty;
    public InitActions(Simulation simulation) {
        this.simulation = simulation;
        grassSpawnQty = simulation.getGrassSpawnQty();
        rockSpawnQty = simulation.getRockSpawnQty();
        treesSpawnQty = simulation.getTreeSpawnQty();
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
    public void addAllCreatureTo(WorldMap worldMap){}
}
