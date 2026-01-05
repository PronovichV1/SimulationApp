package utils;

import model.Entity;

import java.util.*;

public class Utils {

    public static List<Integer> getRandomListOfIndexesForEntities(HashMap<Integer, Entity> map, int populationQty){
        /// checking the woldMap on how many empty indexes we have and collect them into ArrayList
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
