package model;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;

import java.util.ArrayDeque;

public class Predator extends Creature{

    private int attackPower;
    private int attackRange;

    public Predator(int speed, int hitPoints, int attackPower
            , int attackRange, MoveStrategy moveStrategy, AttackStrategy attackStrategy
            , EatStrategy eatStrategy) {

        super(speed, hitPoints);
        pathToFood = new ArrayDeque<>();
        this.attackPower = attackPower;
        this.attackRange = attackRange;
        this.moveStrategy = moveStrategy;
        this.attackStrategy = attackStrategy;
        this.eatStrategy = eatStrategy;
    }


    @Override
    public void takeTurn(WorldMap worldMap) {
            attackStrategy.attack(this, worldMap);
            eatStrategy.eat(this, worldMap);
            moveStrategy.move(this, worldMap);

    }

    public int getAttackRange() {
        return attackRange;
    }

    public int getAttackPower() {
        return attackPower;
    }
}
