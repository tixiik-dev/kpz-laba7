package bridge;

import common.GameLog;

import java.util.List;

public class Barrier extends Skill {
    public Barrier(Element element) { super(element); }

    @Override public String getName() { return "Захисний бар'єр"; }

    @Override
    public void use(String caster, List<String> allies) {
        GameLog.log("Уміння:" + getName(),
                caster + " ставить бар'єр " + element.getName()
                        + ", захищено союзників: " + allies.size());
        GameLog.log("Уміння:" + getName(),
                "кожен, хто вдарить по бар'єру, отримає ефект: " + element.getEffectName());
    }
}
