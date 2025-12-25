package engine;

import model.WorldMap;
import ui.SimulationManager;

public class Simulation {

    private final WorldMap worldMap;
    private final int creatureSpeed;
    private final int hitPoints;
    private final int attackPower;
    private final int attackRange;
    private final int herbivoreSpawnQty;
    private final int predatorSpawnQty;
    private final int rockSpawnQty;
    private final int treeSpawnQty;
    private final int grassSpawnQty;
    private final Actions actions;

    private final SimulationManager simulationManager;

    private int roundCount;

    Simulation(SimulationBuilder builder) {
        this.worldMap = builder.worldMap;
        this.creatureSpeed = builder.creatureSpeed;
        this.hitPoints = builder.hitPoints;
        this.attackPower = builder.attackPower;
        this.attackRange = builder.attackRange;
        this.herbivoreSpawnQty = builder.herbivoreSpawnQty;
        this.predatorSpawnQty = builder.predatorSpawnQty;
        this.rockSpawnQty = builder.rockSpawnQty;
        this.treeSpawnQty = builder.treeSpawnQty;
        this.grassSpawnQty = builder.grassSpawnQty;
        actions = new Actions(this);
        simulationManager = new SimulationManager();
        roundCount = 0;
    }





    public int getCreatureSpeed() {
        return creatureSpeed;
    }

    public WorldMap getWorldMap() {
        return worldMap;
    }

    public int getGrassSpawnQty() {
        return grassSpawnQty;
    }

    public int getTreeSpawnQty() {
        return treeSpawnQty;
    }

    public int getRockSpawnQty() {
        return rockSpawnQty;
    }

    public int getPredatorSpawnQty() {
        return predatorSpawnQty;
    }

    public int getHerbivoreSpawnQty() {
        return herbivoreSpawnQty;
    }

    public int getAttackRange() {
        return attackRange;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void run(){

    }
    public void pause(){

    }
    public void exit(){

    }



}
