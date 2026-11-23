import bridge.BridgeRunner;
import flyweight.FlyweightRunner;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        // Щоб кирилиця коректно виводилась у будь-якій консолі
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        BridgeRunner.runSituation1();
        System.out.println();
        FlyweightRunner.runSituation2();
        // Ситуація 3 (Composite) — наступний крок
    }
}
