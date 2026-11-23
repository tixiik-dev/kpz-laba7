package bridge;

import common.GameLog;

import java.util.List;

public class AreaStrike extends Skill {
    public AreaStrike(Element element) { super(element); }

    @Override public String getName() { return "Удар по площі"; }

    @Override
    public void use(String caster, List<String> targets) {
        GameLog.log("Уміння:" + getName(),
                caster + " б'є по площі ударом " + element.getName()
                        + ", уражено цілей: " + targets.size());
        for (String t : targets) {
            element.applyEffect(t);
        }
    }
}
