package model;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;

import java.util.ArrayDeque;

public abstract class Creature extends Entity{
    protected int speed;
    protected int hitPoints;

    protected ArrayDeque<Integer> pathToFood;
    protected MoveStrategy moveStrategy;
    protected AttackStrategy attackStrategy;
    protected EatStrategy eatStrategy;

    public Creature(int speed, int hitPoints){
        this.speed = speed;
        this.hitPoints = hitPoints;
        this.pathToFood = new ArrayDeque<>();
    }

    public abstract void takeTurn(WorldMap worldMap);

    public void setPathToFood(ArrayDeque<Integer> pathToFood) {
        this.pathToFood = pathToFood;
    }

    public ArrayDeque<Integer> getPathToFood() {
        return pathToFood;
    }

    public int getSpeed() {
        return speed;
    }

}
