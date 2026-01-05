package model;

import ui.CellType;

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

    public synchronized HashMap<Integer, Entity> getWorldMap() {
        return this.worldMap;
    }

    public synchronized Entity getCell(int cell){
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

    public CellType getCellType(int row, int col) {
        int index = (row * this.width) + col;
        Entity entity = worldMap.get(index);

        if (entity == null) return CellType.EMPTY_CELL;
        if (entity instanceof Predator) return CellType.PREDATOR;
        if (entity instanceof Herbivore) return CellType.HERBIVORE;
        if (entity instanceof Grass) return CellType.GRASS;
        if (entity instanceof Rock) return CellType.ROCK;
        if (entity instanceof Tree) return CellType.TREE;

        return CellType.EMPTY_CELL;
    }

    public List<Creature> getAllCreaturesFromTheMap() {
        List<Creature> creatureList = worldMap.entrySet().stream()
                .filter(e -> e.getValue() instanceof Creature)
                .map(e -> (Creature) e.getValue())
                .sorted((c1, c2) -> {
                    if(c1 instanceof Herbivore && c2 instanceof Predator) return -1;
                    if (c1 instanceof Predator && c2 instanceof Herbivore) return 1;
                    return 0;
                })
                .toList();
        return creatureList;
    }

    public boolean isAccurateHerbivoreQty() {
       int herbivoreCount = (int) worldMap.entrySet().stream().filter(c -> c.getValue() instanceof Herbivore).count();
       return herbivoreCount > 2;
    }

    public boolean isAccuratePredatorQty() {
        int predatorCount = (int) worldMap.entrySet().stream().filter(c -> c.getValue() instanceof Predator).count();
        return predatorCount > 2;
    }

    public boolean isAccurateGrassQty() {
        int grassCount = (int) worldMap.entrySet().stream().filter(c -> c.getValue() instanceof Grass).count();
        return grassCount > 2;
    }
}
