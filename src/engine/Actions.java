package engine;

import model.WorldMap;

public class Actions {
    private Simulation simulation;
    private  InitActions initActions;
    private  TurnActions turnActions;


    public Actions(Simulation simulation) {
        this.simulation = simulation;
        initActions = new InitActions(simulation);
        turnActions = new TurnActions(simulation);
    }

    public void initAllObjectsAndEntity(WorldMap worldMap){
        initActions.addAllObjectsTo(worldMap);
        initActions.addAllCreatureTo(worldMap);
    }
    public void turnActionOnAllCreatures(WorldMap worldMap){
        turnActions.checkPathToFood(worldMap);
        turnActions.attackPray(worldMap);
        turnActions.eatGrass(worldMap);
        turnActions.makeMove(worldMap);
    }
}
