package model;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;

import java.util.ArrayDeque;

public class Herbivore extends Creature{

    public Herbivore(int speed, int hitPoints, MoveStrategy moveStrategy,EatStrategy eatStrategy) {
        super(speed, hitPoints);
        this.moveStrategy = moveStrategy;
        this.eatStrategy = eatStrategy;
        pathToFood = new ArrayDeque<>();
    }

    @Override
    public void takeTurn(WorldMap worldMap) {
            eatStrategy.eat(this, worldMap);
            moveStrategy.move(this, worldMap);
    }
}
