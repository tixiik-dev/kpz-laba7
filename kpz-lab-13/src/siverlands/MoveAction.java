package siverlands;

import java.util.Map;

/** ConcreteCommand: переміщення бійця. */
public class MoveAction implements GameAction {
    private final Fighter actor;
    private final int dx;
    private final int dy;

    public MoveAction(Fighter actor, int dx, int dy) {
        this.actor = actor;
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public boolean execute() {
        actor.move(dx, dy);
        EventLog.log("MoveAction", "виконано: " + describe());
        return true;
    }

    @Override
    public void undo() {
        actor.move(-dx, -dy);
        EventLog.log("MoveAction", "скасовано: " + describe());
    }

    @Override
    public String describe() {
        return actor.getName() + " рухається на (" + dx + "; " + dy + ")";
    }

    @Override
    public GameAction copyFor(Map<Fighter, Fighter> replacements) {
        return new MoveAction(replacements.get(actor), dx, dy);
    }
}
