import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Допоміжний клас: журнал у форматі [час] [джерело] подія. Час умовний. */
public final class GameLogger {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static LocalTime time = LocalTime.of(12, 0, 0);

    private GameLogger() {
    }

    public static void log(String source, String message) {
        System.out.println("[" + time.format(FORMAT) + "] [" + source + "] " + message);
        time = time.plusSeconds(1);
    }
}
