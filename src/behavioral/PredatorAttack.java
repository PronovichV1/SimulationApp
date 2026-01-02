package behavioral;

import model.Creature;
import model.Herbivore;
import model.Predator;
import model.WorldMap;

public class PredatorAttack implements AttackStrategy{
    @Override
    public void attack(Creature creature, WorldMap worldMap) {
        /// If Predator cannot act exit from fori
        if (creature.getCanAct() == false) return;
        int attackRange = ((Predator) creature).getAttackRange();
        int attackPower = ((Predator) creature).getAttackPower();

        for (int i = 0; i < attackRange; i++) {
            Integer nextCell = creature.getPathToFood().peek();
            if (nextCell == null) break;
            if (worldMap.getCell(nextCell) instanceof Herbivore){
                int herbivoreHP = ((Herbivore) worldMap.getCell(nextCell)).getHitPoints() - attackPower;
                if (herbivoreHP < 1){
                    herbivoreHP = 0;
                }
                ((Herbivore) worldMap.getCell(nextCell)).setHitPoints(herbivoreHP);
                creature.spentAction();
                break;
            }
        }
    }
}
