package siverlands;

import java.util.Map;

/** ConcreteCommand: застосування уміння, що витрачає ману. */
public class SkillAction implements GameAction {
    private final Fighter caster;
    private final Fighter target;
    private final String skillName;
    private final int manaCost;
    private final int damage;
    private int dealtDamage;

    public SkillAction(Fighter caster, Fighter target, String skillName, int manaCost, int damage) {
        this.caster = caster;
        this.target = target;
        this.skillName = skillName;
        this.manaCost = manaCost;
        this.damage = damage;
    }

    @Override
    public boolean execute() {
        if (caster.getMana() < manaCost) {
            EventLog.log("SkillAction", "не виконано: " + describe() + " - бракує мани");
            return false;
        }
        caster.changeMana(-manaCost);
        dealtDamage = target.takeDamage(damage);
        EventLog.log("SkillAction", "виконано: " + describe() + ", завдано шкоди " + dealtDamage);
        return true;
    }

    @Override
    public void undo() {
        caster.changeMana(manaCost);
        target.heal(dealtDamage);
        EventLog.log("SkillAction", "скасовано: " + describe()
                + ", повернуто ману " + manaCost + " і HP " + dealtDamage);
    }

    @Override
    public String describe() {
        return caster.getName() + " застосовує уміння «" + skillName + "» проти " + target.getName();
    }

    @Override
    public GameAction copyFor(Map<Fighter, Fighter> replacements) {
        return new SkillAction(replacements.get(caster), replacements.get(target),
                skillName, manaCost, damage);
    }
}
