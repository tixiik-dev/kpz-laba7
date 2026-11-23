package bridge;

import common.GameLog;

public class IceElement implements Element {
    @Override public String getName() { return "криги"; }
    @Override public String getEffectName() { return "уповільнення"; }

    @Override
    public void applyEffect(String target) {
        GameLog.log("Стихія:Крига", target + " уповільнено на 3 с");
    }
}
