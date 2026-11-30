package lab15.monster;

/** ConcreteState: обхід території біля місця спавну. */
public class PatrolState implements MonsterState {
    private static final int RADIUS = 2;
    private int offset = RADIUS;

    @Override
    public String name() {
        return "Патрулювання";
    }

    @Override
    public void update(Monster monster, Player player) {
        int distance = monster.distanceTo(player);
        if (monster.isLowHealth() && distance <= Monster.LOSE_RANGE) {
            monster.changeState(new FleeState(), "мало здоров'я");
        } else if (distance <= Monster.DETECT_RANGE) {
            monster.changeState(new ChaseState(), "гравець поруч (відстань " + distance + ")");
        } else {
            monster.moveTowards(monster.getSpawnPosition() + offset, RADIUS);
            offset = -offset;
            monster.log("обходить територію, позиція " + monster.getPosition());
        }
    }
}
