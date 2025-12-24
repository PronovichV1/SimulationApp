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

    public void setMoveStrategy(MoveStrategy moveStrategy){}

    public void setAttackStrategy(AttackStrategy attackStrategy){}

    public void setEatStrategy(EatStrategy eatStrategy){}

    public void takeTurn(WorldMap worldMap){}
}
