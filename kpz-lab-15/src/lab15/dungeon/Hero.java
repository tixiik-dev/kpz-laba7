package lab15.dungeon;

/** Герой, який проходить підземелля. */
public class Hero {
    private final String name;
    private final int level;
    private int gold;

    public Hero(String name, int level) {
        this.name = name;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        gold += amount;
    }
}
