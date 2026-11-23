package bridge;

import common.GameLog;

public class LightningElement implements Element {
    @Override public String getName() { return "блискавки"; }
    @Override public String getEffectName() { return "оглушення"; }

    @Override
    public void applyEffect(String target) {
        GameLog.log("Стихія:Блискавка", target + " оглушено на 2 с");
    }
}
