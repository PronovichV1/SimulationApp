package ui;

import engine.Simulation;
import engine.SimulationBuilder;
import model.WorldMap;

/// Class for Simulation run
public class SimulationManager {
    private Simulation simulation;
    private Thread thread;

    private final int mapWidth = 25;
    private final int mapHeight = 25;

    /// make rule for simulation
    public void start() {
        if(thread == null || !thread.isAlive()){
           simulation = new SimulationBuilder()
                    .worldMap(new WorldMap(mapWidth,mapHeight))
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
           thread = new Thread(simulation);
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
        return simulation == null ? null : simulation.getWorldMap();
    }

    public int getMapWidth() {
        return mapWidth;
    }

    public int getMapHeight() {
        return mapHeight;
    }
}
