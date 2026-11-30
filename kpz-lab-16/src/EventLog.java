import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Консольний журнал подій у форматі [час] [джерело] подія. */
public final class EventLog {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    // Умовний ігровий час: кожна подія зсуває його на 1 секунду.
    private static LocalTime time = LocalTime.of(12, 0, 0);

    private EventLog() {
    }

    public static void log(String source, String event) {
        System.out.println("[" + time.format(FORMAT) + "] [" + source + "] " + event);
        time = time.plusSeconds(1);
    }
}
