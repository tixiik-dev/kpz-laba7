/** Observer: спільний інтерфейс усіх систем, що стежать за діями гравця. */
public interface PlayerObserver {
    String getName();

    void onPlayerAction(PlayerEvent event);
}
