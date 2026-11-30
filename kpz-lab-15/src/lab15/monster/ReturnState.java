package lab15.monster;

/** ConcreteState: повернення на місце спавну. */
public class ReturnState implements MonsterState {
    private static final int SPEED = 5;

    @Override
    public String name() {
        return "Повернення";
    }

    @Override
    public void update(Monster monster, Player player) {
        int distance = monster.distanceTo(player);
        if (distance <= Monster.DETECT_RANGE) {
            MonsterState next = monster.isLowHealth() ? new FleeState() : new ChaseState();
            monster.changeState(next, "гравець знову поруч");
        } else if (monster.getPosition() == monster.getSpawnPosition()) {
            monster.changeState(new PatrolState(), "дістався місця спавну");
        } else {
            monster.moveTowards(monster.getSpawnPosition(), SPEED);
            monster.log("повертається на місце спавну, позиція " + monster.getPosition());
        }
    }
}
