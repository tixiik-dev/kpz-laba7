/** ConcreteObserver: видає досягнення за перше вбивство та за нові рівні. */
public class AchievementSystem implements PlayerObserver {
    private boolean firstKillUnlocked = false;

    @Override
    public String getName() {
        return "Система досягнень";
    }

    @Override
    public void onPlayerAction(PlayerEvent event) {
        switch (event.type()) {
            case MONSTER_KILLED -> {
                if (!firstKillUnlocked) {
                    firstKillUnlocked = true;
                    log(event.playerName() + " відкрив досягнення «Перша здобич»");
                } else {
                    log("перевірено вбивство, нових досягнень немає");
                }
            }
            case LEVEL_UP -> log(event.playerName()
                    + " відкрив досягнення «Досягнуто рівень " + event.details() + "»");
            case QUEST_COMPLETED -> log(event.playerName()
                    + " відкрив досягнення за квест «" + event.details() + "»");
        }
    }

    private void log(String message) {
        GameLogger.log(getName(), message);
    }
}
