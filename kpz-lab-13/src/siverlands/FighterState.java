package siverlands;

/** Незмінний знімок стану бійця. Потрібен, щоб порівнювати результати. */
public record FighterState(int health, int mana, int potions, int x, int y) {
    @Override
    public String toString() {
        return "HP=" + health + ", мана=" + mana + ", зілля=" + potions
                + ", позиція=(" + x + "; " + y + ")";
    }
}
