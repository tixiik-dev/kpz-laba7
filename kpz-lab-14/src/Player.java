import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteSubject: гравець. Не знає конкретних систем,
 * працює з ними лише через інтерфейс PlayerObserver.
 */
public class Player implements PlayerSubject {
    private final String name;
    private int level = 1;
    private final List<PlayerObserver> observers = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    @Override
    public void subscribe(PlayerObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            log("підписано отримувача: " + observer.getName());
        }
    }

    @Override
    public void unsubscribe(PlayerObserver observer) {
        if (observers.remove(observer)) {
            log("відписано отримувача: " + observer.getName());
        }
    }

    public void killMonster(String monster) {
        log("вбив монстра: " + monster);
        notifyObservers(PlayerActionType.MONSTER_KILLED, monster);
    }

    public void gainLevel() {
        level++;
        log("отримав рівень " + level);
        notifyObservers(PlayerActionType.LEVEL_UP, String.valueOf(level));
    }

    public void completeQuest(String quest) {
        log("завершив квест: " + quest);
        notifyObservers(PlayerActionType.QUEST_COMPLETED, quest);
    }

    private void notifyObservers(PlayerActionType type, String details) {
        PlayerEvent event = new PlayerEvent(type, name, details);
        // Обходимо копію: підписник може відписатися прямо під час сповіщення.
        for (PlayerObserver observer : List.copyOf(observers)) {
            observer.onPlayerAction(event);
        }
    }

    private void log(String message) {
        GameLogger.log("Гравець " + name, message);
    }
}
