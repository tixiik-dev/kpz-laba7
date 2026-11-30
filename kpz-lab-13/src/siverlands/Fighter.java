package siverlands;

/** Receiver: боєць, стан якого змінюють команди. */
public class Fighter {
    private static final int MAX_HEALTH = 100;

    private final String name;
    private int health;
    private int mana;
    private int potions;
    private int x;
    private int y;

    public Fighter(String name, int health, int mana, int potions, int x, int y) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.potions = potions;
        this.x = x;
        this.y = y;
    }

    public String getName() {
        return name;
    }

    public int getMana() {
        return mana;
    }

    public int getPotions() {
        return potions;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    /** Повертає фактично завдану шкоду (HP не опускається нижче 0). */
    public int takeDamage(int damage) {
        int dealt = Math.min(damage, health);
        health -= dealt;
        return dealt;
    }

    /** Повертає фактично відновлене здоров'я (не більше максимуму). */
    public int heal(int amount) {
        int healed = Math.min(amount, MAX_HEALTH - health);
        health += healed;
        return healed;
    }

    /** Додає (delta > 0) або витрачає (delta < 0) ману. */
    public void changeMana(int delta) {
        mana += delta;
    }

    /** Додає (delta > 0) або витрачає (delta < 0) зілля. */
    public void changePotions(int delta) {
        potions += delta;
    }

    public FighterState snapshot() {
        return new FighterState(health, mana, potions, x, y);
    }

    @Override
    public String toString() {
        return name + ": " + snapshot();
    }
}
