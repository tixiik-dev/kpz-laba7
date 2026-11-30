package siverlands;

/** Імітація сервера гри: отримує повідомлення про дії гравця. */
public class GameServer {
    public void send(String message) {
        EventLog.log("GameServer", "отримано: " + message);
    }
}
