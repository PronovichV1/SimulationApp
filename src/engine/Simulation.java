package engine;

import model.WorldMap;


import static java.lang.Thread.sleep;

public class Simulation implements Runnable{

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


    private int roundCount;
    private volatile boolean running = true;
    private volatile boolean paused = false;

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

    @Override
    public void run(){
        actions.initAllObjectsAndEntity(worldMap);
        while (running){
            if (!paused) {
                roundCount++;


                /// If the herbivore qty lower than expected, add creatures to the map.
                if (!(worldMap.isAccurateHerbivoreQty())){
                    actions.getInitActions().addHerbivoreToMap(worldMap, predatorSpawnQty);
                }
                /// If the predator qty lower than expected, add creatures to the map.
                if (!(worldMap.isAccuratePredatorQty())){
                    actions.getInitActions().addPredatorToMap(worldMap, herbivoreSpawnQty);
                }
                /// If the Grass qty lower than expected, add creatures to the map.
                if (!(worldMap.isAccurateGrassQty())){
                    actions.getInitActions().addGrassToMap(worldMap, predatorSpawnQty);
                }
                /// All creatures take their move.
                actions.turnActionOnAllCreatures(worldMap);
            }
            sleep();
        }
    }
    public void pause(){
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public void stop(){
        running = false;
    }

    public void sleep(){
        try{
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
