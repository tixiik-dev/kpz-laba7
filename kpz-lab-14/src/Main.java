import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Клас-раннер демонстраційного сценарію. */
public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out),
                true, StandardCharsets.UTF_8));
        runAchievementScenario();
    }

    private static void runAchievementScenario() {
        Player player = new Player("Святослав");
        PlayerObserver achievements = new AchievementSystem();
        PlayerObserver statistics = new PlayerStatistics();
        PlayerObserver quests = new QuestSystem();

        System.out.println("=== Крок 1: досягнення, статистика і квести; вбивство вовка ===");
        player.subscribe(achievements);
        player.subscribe(statistics);
        player.subscribe(quests);
        player.killMonster("Вовк");

        System.out.println();
        System.out.println("=== Крок 2: почалася сезонна подія ===");
        SeasonalEvent seasonalEvent = new SeasonalEvent("Зимове полювання");
        player.subscribe(seasonalEvent);
        player.killMonster("Лісовик");

        System.out.println();
        System.out.println("=== Крок 3: сезонна подія завершилася; новий рівень ===");
        seasonalEvent.finish(player);
        player.gainLevel();
    }
}
