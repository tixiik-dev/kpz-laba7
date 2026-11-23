package bridge;

import common.GameLog;

/** Нова стихія: додається ОДНИМ класом, жоден клас умінь не змінюється. */
public class PoisonElement implements Element {
    @Override public String getName() { return "отрути"; }
    @Override public String getEffectName() { return "отруєння"; }

    @Override
    public void applyEffect(String target) {
        GameLog.log("Стихія:Отрута", target + " отруєно (шкода з часом, знижене лікування)");
    }
}
