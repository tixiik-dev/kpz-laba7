package siverlands;

import java.util.Map;

/** ConcreteCommand: звичайна атака. */
public class AttackAction implements GameAction {
    private final Fighter attacker;
    private final Fighter target;
    private final int damage;
    private int dealtDamage; // потрібно для точного скасування

    public AttackAction(Fighter attacker, Fighter target, int damage) {
        this.attacker = attacker;
        this.target = target;
        this.damage = damage;
    }

    @Override
    public boolean execute() {
        dealtDamage = target.takeDamage(damage);
        EventLog.log("AttackAction", "виконано: " + describe() + ", завдано шкоди " + dealtDamage);
        return true;
    }

    @Override
    public void undo() {
        target.heal(dealtDamage);
        EventLog.log("AttackAction", "скасовано: " + describe() + ", повернуто HP " + dealtDamage);
    }

    @Override
    public String describe() {
        return attacker.getName() + " атакує " + target.getName() + " (сила " + damage + ")";
    }

    @Override
    public GameAction copyFor(Map<Fighter, Fighter> replacements) {
        return new AttackAction(replacements.get(attacker), replacements.get(target), damage);
    }
}
