package bridge;

/** Implementor: стихія визначає ефект, який отримує ціль. */
public interface Element {
    String getName();

    String getEffectName();

    /** Застосовує ефект стихії до цілі. */
    void applyEffect(String target);
}
