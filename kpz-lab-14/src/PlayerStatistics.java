/** ConcreteObserver: веде лічильники дій гравця. */
public class PlayerStatistics implements PlayerObserver {
    private int monstersKilled = 0;
    private int levelsGained = 0;
    private int questsCompleted = 0;

    @Override
    public String getName() {
        return "Статистика гравця";
    }

    @Override
    public void onPlayerAction(PlayerEvent event) {
        switch (event.type()) {
            case MONSTER_KILLED -> monstersKilled++;
            case LEVEL_UP -> levelsGained++;
            case QUEST_COMPLETED -> questsCompleted++;
        }
        GameLogger.log(getName(), "оновлено: вбито монстрів - " + monstersKilled
                + ", отримано рівнів - " + levelsGained
                + ", завершено квестів - " + questsCompleted);
    }
}
