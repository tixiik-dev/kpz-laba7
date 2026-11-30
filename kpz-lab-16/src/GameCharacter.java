import java.util.ArrayList;
import java.util.List;

/** Originator: персонаж, який сам створює та відновлює знімки свого стану. */
public class GameCharacter {
    private final String name;
    private int health;
    private int mana;
    private int strength;
    private String position;
    private final List<String> inventory = new ArrayList<>();
    private final List<String> activeQuests = new ArrayList<>();

    public GameCharacter(String name, int health, int mana, int strength, String position) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.strength = strength;
        this.position = position;
    }

    public void addItem(String item) {
        inventory.add(item);
        EventLog.log(name, "отримано предмет: " + item);
    }

    public void loseItem(String item) {
        if (inventory.remove(item)) {
            EventLog.log(name, "втрачено предмет: " + item);
        }
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
        EventLog.log(name, "отримано шкоду " + damage + ", здоров'я: " + health);
    }

    public void spendMana(int amount) {
        mana = Math.max(0, mana - amount);
        EventLog.log(name, "витрачено ману " + amount + ", мана: " + mana);
    }

    public void moveTo(String newPosition) {
        position = newPosition;
        EventLog.log(name, "переміщення в локацію: " + newPosition);
    }

    public void startQuest(String quest) {
        activeQuests.add(quest);
        EventLog.log(name, "розпочато квест: " + quest);
    }

    public void printState(String label) {
        EventLog.log(name, label + ": здоров'я=" + health
                + ", мана=" + mana
                + ", сила=" + strength
                + ", позиція=" + position
                + ", інвентар=" + inventory
                + ", квести=" + activeQuests);
    }

    public CharacterMemento save() {
        EventLog.log(name, "створено знімок стану");
        return new Snapshot(this);
    }

    public void restore(CharacterMemento memento) {
        if (!(memento instanceof Snapshot snapshot)) {
            throw new IllegalArgumentException("Невідомий тип збереження");
        }
        health = snapshot.health;
        mana = snapshot.mana;
        strength = snapshot.strength;
        position = snapshot.position;
        inventory.clear();
        inventory.addAll(snapshot.inventory);
        activeQuests.clear();
        activeQuests.addAll(snapshot.activeQuests);
        EventLog.log(name, "стан відновлено зі знімка");
    }

    /**
     * ConcreteMemento: незмінний знімок стану.
     * Клас приватний, тому прочитати його поля може лише GameCharacter.
     */
    private static final class Snapshot implements CharacterMemento {
        private final int health;
        private final int mana;
        private final int strength;
        private final String position;
        private final List<String> inventory;
        private final List<String> activeQuests;

        private Snapshot(GameCharacter source) {
            health = source.health;
            mana = source.mana;
            strength = source.strength;
            position = source.position;
            // Копії списків: подальші зміни персонажа не впливають на знімок.
            inventory = List.copyOf(source.inventory);
            activeQuests = List.copyOf(source.activeQuests);
        }

        @Override
        public String getDescription() {
            return "позиція: " + position + ", здоров'я: " + health;
        }
    }
}
