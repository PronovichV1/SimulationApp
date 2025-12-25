package model;

import java.util.HashMap;

public class WorldMap {

    private HashMap<Integer,Entity> worldMap;
    private int width;
    private int heigh;


    public WorldMap(int width, int heigh){
        this.width = width;
        this.heigh = heigh;
        worldMap = new HashMap<>();
    }



    public Entity getCell(int cell){
        return worldMap.get(cell);
    }

    public int getWidth() {
        return width;
    }

    public int getHeigh() {
        return heigh;
    }
}
