package lab15.dungeon;

import java.util.List;
import lab15.log.GameLog;

/** AbstractClass: задає незмінну послідовність етапів проходження. */
public abstract class Dungeon {
    private static final int GOLD_PER_LEVEL = 50;

    private final String title;
    private final int requiredLevel;

    protected Dungeon(String title, int requiredLevel) {
        this.title = title;
        this.requiredLevel = requiredLevel;
    }

    /** Template Method: final, тому підкласи не можуть змінити порядок етапів. */
    public final void complete(Hero hero) {
        if (!enter(hero)) {
            return;
        }
        List<String> rooms = generateRooms();
        log("Етап 2/5, генерація кімнат: " + String.join(", ", rooms));
        passRooms(hero, rooms);
        fightBoss(hero, createBoss());
        giveReward(hero);
    }

    private boolean enter(Hero hero) {
        boolean allowed = hero.getLevel() >= requiredLevel;
        log("Етап 1/5, вхід: " + hero.getName() + ", рівень " + hero.getLevel()
                + " (потрібен " + requiredLevel + ") - " + (allowed ? "допущено" : "відмова"));
        return allowed;
    }

    private void passRooms(Hero hero, List<String> rooms) {
        for (String room : rooms) {
            log("Етап 3/5, проходження: " + hero.getName() + " входить у кімнату \"" + room + "\"");
            handleTraps(hero, room);
        }
    }

    private void fightBoss(Hero hero, Boss boss) {
        log("Етап 4/5, бій з босом: " + boss.name() + " " + boss.attack());
        log("Етап 4/5, бій з босом: " + hero.getName() + " долає боса: " + boss.name());
    }

    /** Правила нагороди описані лише тут і діють для всіх типів. */
    private void giveReward(Hero hero) {
        int reward = requiredLevel * GOLD_PER_LEVEL;
        hero.addGold(reward);
        log("Етап 5/5, нагорода: " + reward + " золота, усього в героя " + hero.getGold());
    }

    /** Обов'язковий крок: свої кімнати. */
    protected abstract List<String> generateRooms();

    /** Обов'язковий крок: свій бос. */
    protected abstract Boss createBoss();

    /** Hook: необов'язковий крок із поведінкою за замовчуванням. */
    protected void handleTraps(Hero hero, String room) {
        log("Пастки (за замовчуванням): пасток не виявлено");
    }

    protected final void log(String event) {
        GameLog.log(title, event);
    }
}
