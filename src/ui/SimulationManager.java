package ui;

import engine.Simulation;
import engine.WorldMap;

/// Class for Simulation run
public class SimulationManager {
    private Simulation simulation;
    private Thread thread;

    /// make rule for simulation
    public void start() {
        if(thread == null || !thread.isAlive()){
           simulation = new Simulation();
           thread = new Thread(simulation);
           thread.start();
        }
    }

    public void pause(){
        if(simulation != null) {
            simulation.getPause();
        }
    }

    public void stop() {
        if (simulation != null){
            simulation.stop();
        }
    }

    public WorldMap getWorldMap(){
        return simulation.getWorldMap();
    }

}
