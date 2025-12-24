package model;

import java.util.ArrayDeque;

public class Herbivore extends Creature{

    public Herbivore(int speed, int hitPoints) {
        super(speed, hitPoints);
        pathToFood = new ArrayDeque<>();
    }

    @Override
    public void takeTurn(WorldMap worldMap) {}
}
