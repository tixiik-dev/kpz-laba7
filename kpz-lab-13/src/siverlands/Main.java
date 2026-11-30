package siverlands;

import java.util.List;
import java.util.Map;

/** Client: створює бійців і команди та відтворює демонстраційний сценарій. */
public class Main {
    /** Учасники завершеного бою та запис його дій. */
    private record BattleResult(Fighter hero, Fighter enemy, List<GameAction> record) {
    }

    public static void main(String[] args) {
        runPlayerActionsScenario();
    }

    /** Ситуація 1: дії гравця і повтор бою. */
    private static void runPlayerActionsScenario() {
        GameServer server = new GameServer();
        BattleResult original = runBattle(server);
        runReplay(server, original);
        runTraining(server);
    }

    private static BattleResult runBattle(GameServer server) {
        title("1. Бій із 5 дій");
        Fighter hero = createHero();
        Fighter enemy = createEnemy();
        BattleController battle = new BattleController(server, false);
        printState(hero, enemy);

        for (GameAction action : createActions(hero, enemy)) {
            battle.perform(action);
        }
        printState(hero, enemy);
        battle.undoLast(); // у звичайному бою скасування заборонене

        return new BattleResult(hero, enemy, battle.getHistory());
    }

    private static void runReplay(GameServer server, BattleResult original) {
        title("2. Повтор бою на нових персонажах");
        EventLog.log("Main", "записано дій: " + original.record().size());
        Fighter newHero = createHero();
        Fighter newEnemy = createEnemy();
        Map<Fighter, Fighter> replacements = Map.of(
                original.hero(), newHero, original.enemy(), newEnemy);
        BattleController replay = new BattleController(server, false);
        printState(newHero, newEnemy);

        for (GameAction action : original.record()) {
            replay.perform(action.copyFor(replacements));
        }
        printState(newHero, newEnemy);

        boolean same = newHero.snapshot().equals(original.hero().snapshot())
                && newEnemy.snapshot().equals(original.enemy().snapshot());
        EventLog.log("Main", "результат повтору збігається з оригіналом: " + yesNo(same));
    }

    private static void runTraining(GameServer server) {
        title("3. Режим тренування: скасування двох останніх дій");
        Fighter hero = createHero();
        Fighter enemy = createEnemy();
        BattleController training = new BattleController(server, true);
        List<GameAction> actions = createActions(hero, enemy);

        for (GameAction action : actions.subList(0, 3)) {
            training.perform(action);
        }
        EventLog.log("Main", "стан після 3-ї дії (контрольна точка):");
        printState(hero, enemy);
        FighterState heroCheckpoint = hero.snapshot();
        FighterState enemyCheckpoint = enemy.snapshot();

        for (GameAction action : actions.subList(3, 5)) {
            training.perform(action);
        }
        EventLog.log("Main", "стан після 5-ї дії:");
        printState(hero, enemy);

        training.undoLast();
        training.undoLast();
        printState(hero, enemy);

        boolean restored = hero.snapshot().equals(heroCheckpoint)
                && enemy.snapshot().equals(enemyCheckpoint);
        EventLog.log("Main", "стан повернувся до контрольної точки: " + yesNo(restored));
    }

    private static Fighter createHero() {
        return new Fighter("Богатир", 70, 50, 2, 0, 0);
    }

    private static Fighter createEnemy() {
        return new Fighter("Упир", 100, 30, 0, 5, 0);
    }

    private static List<GameAction> createActions(Fighter hero, Fighter enemy) {
        return List.of(
                new MoveAction(hero, 4, 0),
                new AttackAction(hero, enemy, 15),
                new SkillAction(hero, enemy, "Вогняний удар", 20, 30),
                new PotionAction(hero, 25),
                new AttackAction(hero, enemy, 15));
    }

    private static void printState(Fighter hero, Fighter enemy) {
        EventLog.log("Стан", hero.toString());
        EventLog.log("Стан", enemy.toString());
    }

    private static void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    private static String yesNo(boolean value) {
        return value ? "ТАК" : "НІ";
    }
}
