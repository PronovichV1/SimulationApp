package engine;

import model.Creature;
import model.Predator;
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

    public InitActions getInitActions() {
        return initActions;
    }

    public void initAllObjectsAndEntity(WorldMap worldMap){
        initActions.addAllObjectsTo(worldMap);
        initActions.addAllCreatureTo(worldMap);
    }
    public void turnActionOnAllCreatures(WorldMap worldMap){
        turnActions.checkPathToFood(worldMap);
        turnActions.makeMove(worldMap);

        worldMap.getWorldMap().entrySet().stream()
                .filter(e -> e.getValue() instanceof Creature)
                .map(e -> (Creature) e.getValue())
                .forEach(Creature::resetAction);
    }
}
