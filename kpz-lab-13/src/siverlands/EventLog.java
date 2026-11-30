package siverlands;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Консольний журнал подій у форматі [час] [джерело] подія. Час умовний. */
public final class EventLog {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static LocalTime clock = LocalTime.of(12, 0, 0);

    private EventLog() {
    }

    public static void log(String source, String event) {
        System.out.printf("[%s] [%s] %s%n", clock.format(FORMAT), source, event);
        clock = clock.plusSeconds(1);
    }
}
