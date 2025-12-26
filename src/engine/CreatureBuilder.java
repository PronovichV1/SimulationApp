package engine;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;
import model.Creature;

public abstract class CreatureBuilder{

    protected int speed;
    protected int hitPoints;
    protected int attackPower;
    protected int attackRange;
    protected MoveStrategy moveStrategy;
    protected AttackStrategy attackStrategy;
    protected EatStrategy eatStrategy;


    public CreatureBuilder speed(int speed){
        this.speed = speed;
        return this;

    }

    public CreatureBuilder hitPoints(int hitPoints){
        this.hitPoints = hitPoints;
        return this;
    }

    public CreatureBuilder attackPower(int attackPower){
        this.attackPower = attackPower;
        return this;

    }

    public CreatureBuilder attackRange(int attackRange){
        this.attackRange = attackRange;
        return this;
    }

    public CreatureBuilder moveStrategy(MoveStrategy moveStrategy){
        this.moveStrategy = moveStrategy;
        return this;
    }

    public CreatureBuilder attackStrategy(AttackStrategy attackStrategy){
        this.attackStrategy = attackStrategy;
        return this;

    }

    public CreatureBuilder eatStrategy(EatStrategy eatStrategy){
        this.eatStrategy = eatStrategy;
        return this;

    }

    public abstract Creature build();
}
