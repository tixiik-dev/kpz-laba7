package siverlands;

import java.util.Map;

/** ConcreteCommand: використання зілля здоров'я. */
public class PotionAction implements GameAction {
    private final Fighter drinker;
    private final int healAmount;
    private int healed; // потрібно для точного скасування

    public PotionAction(Fighter drinker, int healAmount) {
        this.drinker = drinker;
        this.healAmount = healAmount;
    }

    @Override
    public boolean execute() {
        if (drinker.getPotions() == 0) {
            EventLog.log("PotionAction", "не виконано: " + describe() + " - зілля закінчилося");
            return false;
        }
        drinker.changePotions(-1);
        healed = drinker.heal(healAmount);
        EventLog.log("PotionAction", "виконано: " + describe() + ", відновлено HP " + healed);
        return true;
    }

    @Override
    public void undo() {
        drinker.takeDamage(healed);
        drinker.changePotions(1);
        EventLog.log("PotionAction", "скасовано: " + describe() + ", зілля повернуто");
    }

    @Override
    public String describe() {
        return drinker.getName() + " п'є зілля (+" + healAmount + " HP)";
    }

    @Override
    public GameAction copyFor(Map<Fighter, Fighter> replacements) {
        return new PotionAction(replacements.get(drinker), healAmount);
    }
}
