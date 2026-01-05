package model;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;

import java.util.ArrayDeque;

public abstract class Creature extends Entity{
    protected int speed;
    protected int hitPoints;
    protected int currentPosition;

    protected ArrayDeque<Integer> pathToFood;
    protected MoveStrategy moveStrategy;
    protected AttackStrategy attackStrategy;
    protected EatStrategy eatStrategy;
    protected boolean canAct = true;
    protected int deadTime;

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

    public Integer getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }


    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public boolean getCanAct(){
        return canAct;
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

    public void setDeadTime(int deadTime) {
        this.deadTime = deadTime;
    }

    public boolean canDecomposite() {
        return deadTime > 2;
    }

    public int getDeadTime() {
        return deadTime;
    }
}
