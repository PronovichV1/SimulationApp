package behavioral;

import model.*;

import java.util.*;

public class BfsSearchingStrategy implements SearchingStrategy{
    @Override
    public ArrayDeque<Integer> findPath(WorldMap worldMap, int startCell, Class<? extends Entity> targetType) {
        Queue<Integer> queue = new ArrayDeque<>();
        HashSet<Integer> visited = new HashSet<>();
        Map<Integer, Integer> parentMap = new HashMap<>();

        queue.add(startCell);
        visited.add(startCell);


        while(!queue.isEmpty()){
            int currentCell = queue.poll();

            for (int next: worldMap.getNeighbors(currentCell)){
                if (visited.contains(next)) continue;

                Entity entity = worldMap.getCell(next);

                if (entity instanceof Rock) continue;
                if (entity instanceof Tree) continue;
                if (entity instanceof Predator) continue;

                visited.add(next);
                parentMap.put(next, currentCell);

                if (entity != null && targetType.isInstance(entity)) {
                    return buildPath(parentMap, startCell, next);
                }
                queue.add(next);
            }
        }
        return new ArrayDeque<>();
    }

    private ArrayDeque<Integer> buildPath(Map<Integer, Integer> parentMap, int startCell, Integer end) {
        List<Integer> path = new ArrayList<>();
        int curent = end;

        while (curent != startCell){
            path.add(curent);
            curent = parentMap.get(curent);
        }
        path.add(startCell);
        Collections.reverse(path);
        return new ArrayDeque<>(path);
    }
}
