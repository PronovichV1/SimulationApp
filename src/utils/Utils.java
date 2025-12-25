package utils;

import model.Entity;

import java.util.*;

public class Utils {
    /// generate random indexes
    public static HashSet<Integer> generateRandomIndexes(int range, HashMap<Integer, Entity> worldMap){
        HashSet<Integer> result = new HashSet<>();
        int setSize = (int) (Math.random() * range + 1);
        int randomNumber;
        for (int i = 0; i < setSize; i++) {
            randomNumber = (int) (Math.random() * worldMap.size() + 1);
            result.add(randomNumber);
        }
        return result;
    }

    public static List<Integer> getRandomListOfIndexesForEntities(HashMap<Integer, Entity> map, int populationQty){
        /// checking the woldMap on how many empty indexes we have and collect them to ArrayList
        ArrayList<Integer> result = new ArrayList<>(
                map.entrySet().stream()
                        .filter(e -> e.getValue() == null)
                        .map(Map.Entry::getKey).toList());
        /// Randomly shuffle a List
        Collections.shuffle(result);
        /// Return a limited list of Creation.
        return result
                .stream()
                .limit(populationQty)
                .toList();
    }
}
