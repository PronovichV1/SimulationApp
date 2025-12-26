package behavioral;

import model.Entity;
import model.WorldMap;

import java.util.ArrayDeque;

public class BfsSearchingStrategy implements SearchingStrategy{
    @Override
    public ArrayDeque<Integer> findPath(WorldMap worldMap, int startCell, Class<? extends Entity> targetType) {
        return new ArrayDeque<>();
    }
}
