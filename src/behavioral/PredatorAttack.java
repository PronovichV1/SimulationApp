package behavioral;

import model.Creature;
import model.Herbivore;
import model.Predator;
import model.WorldMap;

public class PredatorAttack implements AttackStrategy{
    @Override
    public void attack(Creature creature, WorldMap worldMap) {
        /// If Predator cannot act exit from fori
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;
        int attackRange = ((Predator) creature).getAttackRange();
        int attackPower = ((Predator) creature).getAttackPower();

        Integer targetCell = creature.getPathToFood().peek();
        if (targetCell != null && worldMap.getCell(targetCell) instanceof Herbivore herbivore) {

            int newHP = Math.max(0, herbivore.getHitPoints() - attackPower);
            herbivore.setHitPoints(newHP);
            creature.spentAction();
        }
    }
}
