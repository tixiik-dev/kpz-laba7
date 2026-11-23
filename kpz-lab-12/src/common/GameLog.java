package common;

/** Єдина точка виводу подій у форматі [час] [джерело] подія. Час умовний. */
public final class GameLog {
    private static int seconds = 0;

    private GameLog() {}

    public static void log(String source, String event) {
        seconds++;
        System.out.printf("[12:00:%02d] [%s] %s%n", seconds, source, event);
    }
}
