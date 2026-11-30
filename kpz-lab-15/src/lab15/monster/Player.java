package lab15.monster;

import lab15.log.GameLog;

/** Гравець: для монстра важлива лише його позиція на карті. */
public class Player {
    private int position;

    public Player(int position) {
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    public void moveTo(int newPosition) {
        position = newPosition;
        GameLog.log("Гравець", "переходить у точку " + position);
    }
}
