package lab15.monster;

/** ConcreteState: атака гравця. */
public class AttackState implements MonsterState {
    private static final int DAMAGE = 12;

    @Override
    public String name() {
        return "Атака";
    }

    @Override
    public void update(Monster monster, Player player) {
        int distance = monster.distanceTo(player);
        if (monster.isLowHealth()) {
            monster.changeState(new FleeState(), "здоров'я нижче 20%");
        } else if (distance > Monster.ATTACK_RANGE) {
            monster.changeState(new ChaseState(), "гравець вийшов із зони атаки");
        } else {
            monster.log("кусає гравця, шкода " + DAMAGE);
        }
    }
}
