package behavioral;

import model.*;

public class PredatorAttack implements AttackStrategy{
    @Override
    public void attack(Creature creature, WorldMap worldMap) {
        /// If Predator cannot act exit from fori
        if (!creature.getCanAct() || creature.getPathToFood().isEmpty()) return;


        Integer targetCell = creature.getPathToFood().peek();
        Entity target = worldMap.getCell(targetCell);

        if (target instanceof Herbivore herbivore && herbivore.getHitPoints() > 0) {
            int attackPower = ((Predator) creature).getAttackPower();
            herbivore.setHitPoints(Math.max(0, herbivore.getHitPoints() - attackPower));

            System.out.println("⚔️ Attacked! Herbivore HP now: " + herbivore.getHitPoints());
            creature.spentAction();
        }
    }
}
