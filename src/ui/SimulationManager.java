package ui;

import engine.Simulation;
import model.WorldMap;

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
