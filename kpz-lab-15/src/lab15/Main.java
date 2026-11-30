package lab15;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import lab15.dungeon.Cave;
import lab15.dungeon.Hero;
import lab15.dungeon.IceCastle;
import lab15.dungeon.Swamp;
import lab15.monster.Monster;
import lab15.monster.Player;

/** Раннер: окремий метод для кожної ситуації. */
public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        runMonsterScenario();
        runDungeonScenario();
    }

    private static void runMonsterScenario() {
        System.out.println("=== Завдання 1. Поведінка монстра (State) ===");
        Player player = new Player(30);
        Monster wolf = new Monster("Вовк", 100, 0);
        tick(wolf, player, 2);

        System.out.println("--- Гравець наближається ---");
        player.moveTo(9);
        tick(wolf, player, 6);

        System.out.println("--- Здоров'я вовка падає нижче 20% ---");
        wolf.takeDamage(85);
        tick(wolf, player, 3);

        System.out.println("--- Гравець відходить далеко ---");
        player.moveTo(60);
        tick(wolf, player, 7);
    }

    private static void tick(Monster monster, Player player, int times) {
        for (int i = 0; i < times; i++) {
            monster.update(player);
        }
    }

    private static void runDungeonScenario() {
        System.out.println();
        System.out.println("=== Завдання 2. Проходження підземель (Template Method) ===");
        Hero hero = new Hero("Святослав", 20);
        new Cave().complete(hero);

        System.out.println("--- Та сама процедура: крижаний замок ---");
        new IceCastle().complete(hero);

        System.out.println("--- Новий тип: болото ---");
        new Swamp().complete(hero);
    }
}
