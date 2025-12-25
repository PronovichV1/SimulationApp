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
        initTheMap();
    }

    private void initTheMap(){
        for (int i = 1; i <= width*heigh; i++){
            worldMap.put(i, null);
        }
    }

    public HashMap<Integer, Entity> getWorldMap() {
        return worldMap;
    }

    public Entity getCell(int cell){
        return worldMap.get(cell);
    }

    public void setEntity(int cell, Entity entity){
        worldMap.put(cell, entity);
    }

    public int getWidth() {
        return width;
    }

    public int getHeigh() {
        return heigh;
    }
}
