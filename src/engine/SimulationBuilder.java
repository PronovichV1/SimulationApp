package engine;

import model.WorldMap;
import ui.SimulationManager;

public class SimulationBuilder {
    WorldMap worldMap;
    int creatureSpeed;
    int hitPoints;
    int attackPower;
     int attackRange;
     int herbivoreSpawnQty;
     int predatorSpawnQty;
     int rockSpawnQty;
     int treeSpawnQty;
     int grassSpawnQty;


    public SimulationBuilder worldMap(WorldMap worldMap){
        this.worldMap = worldMap;
        return this;
    }
    public SimulationBuilder creatureSpeed(int creatureSpeed){
        this.creatureSpeed = creatureSpeed;
        return this;
    }
    public SimulationBuilder hitPoints(int hitPoints){
        this.hitPoints = hitPoints;
        return this;
    }
    public SimulationBuilder attackPower(int attackPower){
        this.attackPower = attackPower;
        return this;
    }
    public SimulationBuilder attackRange(int attackRange){
        this.attackRange = attackRange;
        return this;
    }
    public SimulationBuilder herbivoreSpawnQty(int herbivoreSpawnQty){
        this.herbivoreSpawnQty = herbivoreSpawnQty;
        return this;
    }
    public SimulationBuilder predatorSpawnQty(int predatorSpawnQty){
        this.predatorSpawnQty = predatorSpawnQty;
        return this;
    }
    public SimulationBuilder rockSpawnQty(int rockSpawnQty){
        this.rockSpawnQty = rockSpawnQty;
        return this;
    }
    public SimulationBuilder treeSpawnQty(int treeSpawnQty){
        this.treeSpawnQty = treeSpawnQty;
        return this;
    }
    public SimulationBuilder grassSpawnQty(int grassSpawnQty){
        this.grassSpawnQty = grassSpawnQty;
        return this;
    }


    public Simulation build(){
        if (worldMap == null){
            throw new IllegalStateException("WorldMap must be set");
        }
        return new Simulation(this);
    }
}
