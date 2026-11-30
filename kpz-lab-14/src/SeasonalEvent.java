/** ConcreteObserver: тимчасова подія, що нараховує жетони за вбивства. */
public class SeasonalEvent implements PlayerObserver {
    private static final int TOKENS_PER_KILL = 10;
    private final String title;
    private int tokens = 0;

    public SeasonalEvent(String title) {
        this.title = title;
    }

    @Override
    public String getName() {
        return "Сезонна подія «" + title + "»";
    }

    @Override
    public void onPlayerAction(PlayerEvent event) {
        // Подію цікавлять лише вбивства, інші дії вона ігнорує.
        if (event.type() == PlayerActionType.MONSTER_KILLED) {
            tokens += TOKENS_PER_KILL;
            GameLogger.log(getName(), "за вбивство (" + event.details() + ") +"
                    + TOKENS_PER_KILL + " жетонів, усього " + tokens);
        }
    }

    /** Завершує подію та відписує її від гравця. */
    public void finish(PlayerSubject subject) {
        GameLogger.log(getName(), "тиждень минув, подія завершується");
        subject.unsubscribe(this);
    }
}
