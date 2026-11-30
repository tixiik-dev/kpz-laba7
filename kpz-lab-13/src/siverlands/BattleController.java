package siverlands;

import java.util.ArrayList;
import java.util.List;

/**
 * Invoker: виконує команди, веде запис бою, передає дії на сервер
 * і скасовує їх у режимі тренування. Конкретних типів дій не знає.
 */
public class BattleController {
    private final GameServer server;
    private final boolean trainingMode;
    private final List<GameAction> history = new ArrayList<>();

    public BattleController(GameServer server, boolean trainingMode) {
        this.server = server;
        this.trainingMode = trainingMode;
    }

    public void perform(GameAction action) {
        EventLog.log("BattleController", "отримано запит: " + action.describe());
        if (action.execute()) {
            history.add(action); // записуються лише виконані дії
            server.send(action.describe());
        }
    }

    public void undoLast() {
        EventLog.log("BattleController", "отримано запит на скасування");
        if (!trainingMode) {
            EventLog.log("BattleController", "відмова: скасування доступне лише в режимі тренування");
            return;
        }
        if (history.isEmpty()) {
            EventLog.log("BattleController", "немає дій для скасування");
            return;
        }
        GameAction action = history.remove(history.size() - 1);
        action.undo();
        server.send("скасовано дію: " + action.describe());
    }

    /** Копія запису бою: зовні змінити внутрішню історію неможливо. */
    public List<GameAction> getHistory() {
        return List.copyOf(history);
    }
}
