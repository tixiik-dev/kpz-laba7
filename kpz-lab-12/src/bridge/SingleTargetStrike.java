package bridge;

import common.GameLog;

import java.util.List;

public class SingleTargetStrike extends Skill {
    public SingleTargetStrike(Element element) { super(element); }

    @Override public String getName() { return "Удар по одній цілі"; }

    @Override
    public void use(String caster, List<String> targets) {
        String target = targets.get(0);
        GameLog.log("Уміння:" + getName(),
                caster + " б'є " + target + " ударом " + element.getName());
        element.applyEffect(target);
    }
}
