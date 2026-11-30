package lab15.dungeon;

import java.util.List;

/** ConcreteClass: печера, пастки за замовчуванням. */
public class Cave extends Dungeon {
    public Cave() {
        super("Печера", 5);
    }

    @Override
    protected List<String> generateRooms() {
        return List.of("Кажанячий грот", "Підземне озеро");
    }

    @Override
    protected Boss createBoss() {
        return new Boss("Печерний троль", "жбурляє каміння");
    }
}
