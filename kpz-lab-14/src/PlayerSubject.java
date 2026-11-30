/** Subject: об'єкт, на дії якого можна підписатися та відписатися. */
public interface PlayerSubject {
    void subscribe(PlayerObserver observer);

    void unsubscribe(PlayerObserver observer);
}
