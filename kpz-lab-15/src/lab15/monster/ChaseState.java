package lab15.monster;

/** ConcreteState: переслідування гравця. */
public class ChaseState implements MonsterState {
    private static final int SPEED = 3;

    @Override
    public String name() {
        return "Переслідування";
    }

    @Override
    public void update(Monster monster, Player player) {
        int distance = monster.distanceTo(player);
        if (monster.isLowHealth()) {
            monster.changeState(new FleeState(), "здоров'я нижче 20%");
        } else if (distance <= Monster.ATTACK_RANGE) {
            monster.changeState(new AttackState(), "гравець у зоні атаки");
        } else if (distance > Monster.LOSE_RANGE) {
            monster.changeState(new ReturnState(), "гравець далеко (відстань " + distance + ")");
        } else {
            // зупиняється на межі зони атаки
            int speed = Math.min(SPEED, distance - Monster.ATTACK_RANGE);
            monster.moveTowards(player.getPosition(), speed);
            monster.log("біжить за гравцем, відстань " + monster.distanceTo(player));
        }
    }
}
