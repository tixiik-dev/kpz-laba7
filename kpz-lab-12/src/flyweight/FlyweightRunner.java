package flyweight;

import common.GameLog;

import java.util.Random;

/** Демонстраційний сценарій Завдання 2 (Flyweight). */
public class FlyweightRunner {
    private static final String[] TYPES =
            {"Дуб", "Сосна", "Ялина", "Береза", "Кущ", "Камінь"};

    public static void runSituation2() {
        System.out.println("=== Ситуація 2: рослинність на мапі (Flyweight) ===");
        Random rnd = new Random(42);
        Location location = new Location("Дубовий бір");

        GameLog.log("Локація", "розміщення 100000 об'єктів рослинності на «"
                + location.getName() + "»");
        for (int i = 0; i < 100_000; i++) {
            String type = TYPES[rnd.nextInt(TYPES.length)];
            double x = Math.round(rnd.nextDouble() * 50_000) / 10.0;
            double y = Math.round(rnd.nextDouble() * 50_000) / 10.0;
            double scale = 0.8 + Math.round(rnd.nextDouble() * 5) / 10.0;
            int rotation = rnd.nextInt(360);
            location.plant(type, x, y, scale, rotation);
        }

        int objects = location.getObjects().size();
        int types = VegetationTypeFactory.getCreatedCount();
        GameLog.log("Локація", "кількість об'єктів рослинності: " + objects);
        GameLog.log("Фабрика видів", "кількість об'єктів видів: " + types);

        // Повторний запит існуючого виду не створює нового об'єкта
        VegetationTypeFactory.getType("Дуб");
        GameLog.log("Фабрика видів", "повторний запит «Дуб» — видів усе ще: "
                + VegetationTypeFactory.getCreatedCount());

        // Два дуби в різних місцях
        VegetationObject first = null;
        VegetationObject second = null;
        for (VegetationObject o : location.getObjects()) {
            if (o.getType().getName().equals("Дуб")) {
                if (first == null) {
                    first = o;
                } else {
                    second = o;
                }
            }
        }
        GameLog.log("Дуб №1", first.describe());
        GameLog.log("Дуб №2", second.describe());
        GameLog.log("Перевірка", "той самий об'єкт виду? "
                + (first.getType() == second.getType())
                + " (хеш виду: " + Integer.toHexString(System.identityHashCode(first.getType()))
                + " і " + Integer.toHexString(System.identityHashCode(second.getType())) + ")");

        // Умовна оцінка економії пам'яті
        long withoutFlyweight = 0;
        for (VegetationObject o : location.getObjects()) {
            withoutFlyweight += o.getType().getSizeKb();
        }
        long withFlyweight = 0;
        for (VegetationType t : VegetationTypeFactory.getAll().values()) {
            withFlyweight += t.getSizeKb();
        }
        GameLog.log("Пам'ять", "без Flyweight: ~" + withoutFlyweight / 1024
                + " МБ важких даних; з Flyweight: ~" + withFlyweight / 1024 + " МБ (умовна оцінка)");
    }
}
