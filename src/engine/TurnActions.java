package engine;

import model.WorldMap;

public class TurnActions {
    private final Simulation simulation;

    public TurnActions(Simulation simulation) {
        this.simulation = simulation;
    }

    public void checkPathToFood(WorldMap worldMap){}
     public void attackPray(WorldMap worldMap){}
     public void eatGrass(WorldMap worldMap){}
     public void makeMove(WorldMap worldMap){}
}
