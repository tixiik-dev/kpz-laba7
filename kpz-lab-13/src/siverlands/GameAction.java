package siverlands;

import java.util.Map;

/** Command: дія гравця як окремий об'єкт. */
public interface GameAction {
    /** Виконує дію. Повертає false, якщо виконати її неможливо. */
    boolean execute();

    /** Скасовує раніше успішно виконану дію. */
    void undo();

    /** Опис дії для журналу та передачі на сервер. */
    String describe();

    /**
     * Створює нову (ще не виконану) копію дії для інших бійців.
     * Ключ мапи - боєць з оригінального бою, значення - його заміна.
     */
    GameAction copyFor(Map<Fighter, Fighter> replacements);
}
