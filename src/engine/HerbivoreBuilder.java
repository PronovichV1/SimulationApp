package engine;

import model.Creature;
import model.Herbivore;

public class HerbivoreBuilder extends CreatureBuilder{
    @Override
    public Creature build() {
        return new Herbivore(speed
                , hitPoints
                , moveStrategy
                , eatStrategy);
    }
}
