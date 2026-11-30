package lab15.monster;

/** State: спільний інтерфейс усіх станів монстра. */
public interface MonsterState {
    String name();

    void update(Monster monster, Player player);
}
