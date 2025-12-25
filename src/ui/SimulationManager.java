package ui;

import engine.Simulation;
import engine.SimulationBuilder;
import model.WorldMap;

/// Class for Simulation run
public class SimulationManager {
    private Simulation simulation;
    private Thread thread;

    /// make rule for simulation
    public void start() {
        if(thread == null || !thread.isAlive()){
           simulation = new SimulationBuilder()
                    .worldMap(WorldMap.getInstance())
                    .creatureSpeed(2)
                    .hitPoints(100)
                    .attackPower(20)
                    .attackRange(1)
                    .herbivoreSpawnQty(30)
                    .predatorSpawnQty(10)
                    .rockSpawnQty(50)
                    .treeSpawnQty(40)
                    .grassSpawnQty(200)
                    .build();
           thread = new Thread((Runnable) simulation);
           thread.start();
        }
    }

    public void pause(){
        if(simulation != null) {
            simulation.pause();
        }
    }

    public void stop() {
        if (simulation != null){
            simulation.exit();
        }
    }

    public WorldMap getWorldMap(){
        return simulation.getWorldMap();
    }

}
