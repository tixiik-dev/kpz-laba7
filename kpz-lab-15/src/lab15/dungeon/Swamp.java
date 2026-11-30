package lab15.dungeon;

import java.util.List;

/** ConcreteClass: новий тип "болото", доданий одним класом. */
public class Swamp extends Dungeon {
    public Swamp() {
        super("Болото", 8);
    }

    @Override
    protected List<String> generateRooms() {
        return List.of("Туманна гать", "Затоплений гай");
    }

    @Override
    protected Boss createBoss() {
        return new Boss("Болотяна гідра", "плюється отрутою");
    }

    @Override
    protected void handleTraps(Hero hero, String room) {
        log("Пастки (трясовина): " + hero.getName() + " вибирається по купинах");
    }
}
