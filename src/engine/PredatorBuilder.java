package engine;

import model.Creature;
import model.Predator;

public class PredatorBuilder extends CreatureBuilder{
    @Override
    public Creature build() {
        return new Predator(speed
                , hitPoints
                , attackPower
                , attackRange
                , moveStrategy
                , attackStrategy
                , eatStrategy);
    }
}
