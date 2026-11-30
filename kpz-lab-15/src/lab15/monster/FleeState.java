package lab15.monster;

/** ConcreteState: втеча при низькому здоров'ї. */
public class FleeState implements MonsterState {
    private static final int SPEED = 4;

    @Override
    public String name() {
        return "Втеча";
    }

    @Override
    public void update(Monster monster, Player player) {
        int distance = monster.distanceTo(player);
        if (distance > Monster.LOSE_RANGE) {
            monster.changeState(new ReturnState(), "гравець далеко (відстань " + distance + ")");
        } else {
            monster.moveAwayFrom(player.getPosition(), SPEED);
            monster.log("тікає від гравця, відстань " + monster.distanceTo(player));
        }
    }
}
