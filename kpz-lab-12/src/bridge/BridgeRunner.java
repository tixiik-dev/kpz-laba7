package bridge;

import java.util.List;

/** Демонстраційний сценарій Завдання 1 (Bridge). */
public class BridgeRunner {

    public static void runSituation1() {
        System.out.println("=== Ситуація 1: уміння і стихії (Bridge) ===");

        // Вогняний удар по одній цілі
        new SingleTargetStrike(new FireElement())
                .use("Лучник", List.of("Вовк"));

        // Крижаний удар по площі
        new AreaStrike(new IceElement())
                .use("Маг", List.of("Гоблін-1", "Гоблін-2", "Гоблін-3"));

        // Бар'єр блискавки
        new Barrier(new LightningElement())
                .use("Жрець", List.of("Лучник", "Маг", "Воїн"));

        // Нова стихія — один новий клас PoisonElement; отруйний удар по площі
        System.out.println("--- Додано стихію отрути (1 новий клас) ---");
        new AreaStrike(new PoisonElement())
                .use("Друїд", List.of("Бандит-1", "Бандит-2"));

        // Стихію можна міняти під час виконання
        System.out.println("--- Одне й те саме уміння, стихія змінюється в рантаймі ---");
        Element[] elements = { new FireElement(), new IceElement(), new PoisonElement() };
        for (Element e : elements) {
            new SingleTargetStrike(e).use("Воїн", List.of("Тролль"));
        }
    }
}
