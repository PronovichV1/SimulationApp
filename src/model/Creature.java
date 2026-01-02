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
    protected boolean canAct = true;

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

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public boolean getCanAct(){
        return canAct;
    }

    public void setCanAct(boolean canAct) {
        this.canAct = canAct;
    }

    public void spentAction() {
        canAct = false;
    }

    public void heal(int amount) {
        hitPoints += amount;
    }

    public void resetAction(){
        canAct = true;
    }
}
