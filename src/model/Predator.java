package model;

import java.util.ArrayDeque;

public class Predator extends Creature{

    private int attackPower;
    private int attackRange;

    public Predator(int speed, int hitPoints, int attackPower, int attackRange) {
        super(speed, hitPoints);
        pathToFood = new ArrayDeque<>();
        this.attackPower = attackPower;
        this.attackRange = attackRange;
    }

    @Override
    public void takeTurn(WorldMap worldMap) {
    }
}
