/** ConcreteObserver: відстежує прогрес квесту «Мисливець Сіверу». */
public class QuestSystem implements PlayerObserver {
    private static final int REQUIRED_KILLS = 3;
    private int kills = 0;

    @Override
    public String getName() {
        return "Система квестів";
    }

    @Override
    public void onPlayerAction(PlayerEvent event) {
        switch (event.type()) {
            case MONSTER_KILLED -> {
                if (kills < REQUIRED_KILLS) {
                    kills++;
                    log("квест «Мисливець Сіверу»: " + kills + "/" + REQUIRED_KILLS
                            + " (ціль: " + event.details() + ")");
                } else {
                    log("квест «Мисливець Сіверу» вже виконано");
                }
            }
            case LEVEL_UP -> log("рівень " + event.details() + ": доступні нові квести");
            case QUEST_COMPLETED -> log("квест «" + event.details() + "» закрито в журналі");
        }
    }

    private void log(String message) {
        GameLogger.log(getName(), message);
    }
}
