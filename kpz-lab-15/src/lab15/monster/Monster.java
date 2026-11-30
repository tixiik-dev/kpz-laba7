package lab15.monster;

import lab15.log.GameLog;

/** Context: делегує поведінку поточному стану і нічого не знає про конкретні переходи. */
public final class Monster {
    public static final int DETECT_RANGE = 10;
    public static final int ATTACK_RANGE = 2;
    public static final int LOSE_RANGE = 15;
    private static final double LOW_HEALTH_SHARE = 0.2;

    private final String name;
    private final int maxHealth;
    private final int spawnPosition;
    private int health;
    private int position;
    private MonsterState state;

    public Monster(String name, int maxHealth, int spawnPosition) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.spawnPosition = spawnPosition;
        this.position = spawnPosition;
        this.state = new PatrolState();
        log("з'являється в точці " + spawnPosition);
    }

    public void update(Player player) {
        state.update(this, player);
    }

    public void changeState(MonsterState newState, String reason) {
        log(reason + " -> перехід: " + state.name() + " => " + newState.name());
        state = newState;
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
        log("отримує " + damage + " шкоди, здоров'я " + health + "/" + maxHealth);
    }

    /** Крок у бік цілі, не далі за саму ціль. */
    public void moveTowards(int target, int speed) {
        int step = Math.min(speed, Math.abs(target - position));
        position += Integer.signum(target - position) * step;
    }

    /** Крок у протилежний від загрози бік. */
    public void moveAwayFrom(int threat, int speed) {
        position += position >= threat ? speed : -speed;
    }

    public int distanceTo(Player player) {
        return Math.abs(player.getPosition() - position);
    }

    public boolean isLowHealth() {
        return health < maxHealth * LOW_HEALTH_SHARE;
    }

    public int getPosition() {
        return position;
    }

    public int getSpawnPosition() {
        return spawnPosition;
    }

    public void log(String event) {
        GameLog.log(name + " | " + state.name(), event);
    }
}
