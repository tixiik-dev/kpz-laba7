package lab15.dungeon;

import java.util.List;

/** ConcreteClass: руїни, пастки за замовчуванням. */
public class Ruins extends Dungeon {
    public Ruins() {
        super("Руїни", 10);
    }

    @Override
    protected List<String> generateRooms() {
        return List.of("Зала колон", "Стара бібліотека", "Гробниця");
    }

    @Override
    protected Boss createBoss() {
        return new Boss("Кам'яний страж", "б'є кам'яним молотом");
    }
}
