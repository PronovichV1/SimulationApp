package model;

import java.util.*;

public class WorldMap {

    private HashMap<Integer,Entity> worldMap;
    private int width;
    private int height;


    public WorldMap(int width, int heigh){
        this.width = width;
        this.height = heigh;
        worldMap = new HashMap<>();
        initTheMap();
    }

    private void initTheMap(){
        for (int i = 0; i < width * height; i++){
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

    public int getHeight() {
        return height;
    }

    public List<Integer> getNeighbors(int startCell) {
        ArrayList<Integer> result = new ArrayList<>();
        int row = startCell / width;
        int col = startCell % width;

        if(startCell < 0 || startCell > width*height){
            return Collections.emptyList();
        }
        /// UP
        if (row > 0) result.add(startCell - width);
        /// DOWN
        if (row < height - 1) result.add(startCell + width);
        /// LEFT
        if (col > 0) result.add(startCell - 1);
        /// RIGHT
        if (col < width - 1) result.add(startCell + 1);
        return  result;
    }
}
