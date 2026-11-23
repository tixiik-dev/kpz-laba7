package bridge;

import common.GameLog;

public class FireElement implements Element {
    @Override public String getName() { return "вогню"; }
    @Override public String getEffectName() { return "підпал"; }

    @Override
    public void applyEffect(String target) {
        GameLog.log("Стихія:Вогонь", target + " підпалено (шкода з часом)");
    }
}
