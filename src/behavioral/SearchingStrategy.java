package behavioral;

import model.Entity;
import model.WorldMap;

import java.util.ArrayDeque;

public interface SearchingStrategy {
    public ArrayDeque<Integer> findPath(WorldMap worldMap, int startCell, Class<? extends Entity> targetType);
}
