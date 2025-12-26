package engine;

import behavioral.HerbivoreEat;
import behavioral.HerbivoreMove;
import behavioral.PredatorAttack;
import behavioral.PredatorMove;
import model.Creature;

public class CreatureFactory {

    public Creature createHerbivore(Simulation simulation) {
        return new HerbivoreBuilder()
                .speed(simulation.getCreatureSpeed())
                .hitPoints(simulation.getHitPoints())
                .moveStrategy(new HerbivoreMove())
                .eatStrategy(new HerbivoreEat())
                .build();
    }

    public Creature createPredator(Simulation simulation) {
        return new PredatorBuilder()
                .speed(simulation.getCreatureSpeed())
                .hitPoints(simulation.getHitPoints())
                .attackPower(simulation.getAttackPower())
                .attackRange(simulation.getAttackRange())
                .moveStrategy(new PredatorMove())
                .attackStrategy(new PredatorAttack())
                .eatStrategy(new PredatorEat())
                .build();
    }
}
