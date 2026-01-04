package behavioral;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class PredatorAttack implements AttackStrategy {
    @Override
    public void attack(Creature creature, WorldMap worldMap) {
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;

        int attackRange = ((Predator) creature).getAttackRange();
        int attackPower = ((Predator) creature).getAttackPower();

        List<Integer> pathList = new ArrayList<>(creature.getPathToFood());

        int lookDistance = Math.min(attackRange, pathList.size());

        for (int i = 0; i < lookDistance; i++) {
            Integer targetCell = pathList.get(i);
            Entity target = worldMap.getCell(targetCell);

            if (target instanceof Rock || target instanceof Tree) {
                break;
            }

            if (target instanceof Herbivore herbivore) {
                if (herbivore.getHitPoints() > 0) {
                    int newHP = Math.max(0, herbivore.getHitPoints() - attackPower);
                    herbivore.setHitPoints(newHP);
                    creature.spentAction();
                    return;
                }
            }
        }
    }
}
