package engine;

import behavioral.AttackStrategy;
import behavioral.EatStrategy;
import behavioral.MoveStrategy;
import model.Creature;

public class CreatureBuilder{
    private String name;
    private int speed;
    private int hitPoints;
    private int attackPower;
    private int attackRange;
    private MoveStrategy moveStrategy;
    private AttackStrategy attackStrategy;
    private EatStrategy eatStrategy;

    public CreatureBuilder name(String name){
        return null;
    }

    public CreatureBuilder speed(int speed){
        return null;
    }

    public CreatureBuilder hitPoints(int hitPoints){
        return null;
    }

    public CreatureBuilder attackPower(int attackPower){
        return null;
    }

    public CreatureBuilder attackRange(int attackRange){
        return null;
    }

    public CreatureBuilder moveStrategy(MoveStrategy moveStrategy){return null;}

    public CreatureBuilder attackStrategy(AttackStrategy attackStrategy){
        return null;
    }

    public CreatureBuilder eatStrategy(EatStrategy eatStrategy){
        return null;
    }

    public Creature build(){
        return null;
    }



}
