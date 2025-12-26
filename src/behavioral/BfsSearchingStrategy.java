package behavioral;

import model.Entity;
import model.WorldMap;

import java.util.*;

public class BfsSearchingStrategy implements SearchingStrategy{
    @Override
    public ArrayDeque<Integer> findPath(WorldMap worldMap, int startCell, Class<? extends Entity> targetType) {
        Queue<Integer> queue = new ArrayDeque();
        HashSet<Integer> visited = new HashSet<>();
        HashMap<Integer, Entity> parentMap = new HashMap<>();

        queue.add(startCell);
        visited.add(startCell);

        while(!queue.isEmpty()){
            int currentCell = queue.poll();
            List<Integer> neighbors = worldMap.getNeighbors(startCell);

               /// if yes stop BFS
               break;

        }

        return new ArrayDeque<>();

    }
}
