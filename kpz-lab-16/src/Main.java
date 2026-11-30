/** Раннер: демонстраційні сценарії лабораторної роботи. */
public class Main {
    public static void main(String[] args) {
        demoSaveProgress();
    }

    /** Завдання 1: збереження прогресу (Memento). */
    private static void demoSaveProgress() {
        GameCharacter hero = new GameCharacter("Богдан", 100, 50, 15, "Табір біля лісу");
        SaveManager saveManager = new SaveManager();

        EventLog.log("Main", "=== Підготовка персонажа ===");
        hero.addItem("Меч");
        hero.addItem("Щит");
        hero.addItem("Зілля здоров'я");
        hero.startQuest("Перемогти лісового вовка");

        EventLog.log("Main", "=== Збереження в слот 1 перед боєм ===");
        hero.printState("стан перед збереженням");
        saveManager.saveToSlot(1, hero);
        hero.printState("стан після збереження");

        EventLog.log("Main", "=== Бій ===");
        hero.printState("стан до бою");
        hero.moveTo("Лігво вовка");
        hero.takeDamage(70);
        hero.spendMana(30);
        hero.loseItem("Зілля здоров'я");
        hero.loseItem("Щит");
        hero.printState("стан після бою");

        EventLog.log("Main", "=== Збереження в слот 2 після бою ===");
        hero.printState("стан перед збереженням");
        saveManager.saveToSlot(2, hero);
        hero.printState("стан після збереження");

        EventLog.log("Main", "=== Відновлення слота 1 ===");
        hero.printState("стан до відновлення");
        saveManager.loadFromSlot(1, hero);
        hero.printState("стан після відновлення");

        EventLog.log("Main", "=== Відновлення слота 2 ===");
        hero.printState("стан до відновлення");
        saveManager.loadFromSlot(2, hero);
        hero.printState("стан після відновлення");
    }
}
