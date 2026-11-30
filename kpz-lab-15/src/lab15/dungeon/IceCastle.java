package lab15.dungeon;

import java.util.List;

/** ConcreteClass: крижаний замок із власними пастками. */
public class IceCastle extends Dungeon {
    public IceCastle() {
        super("Крижаний замок", 15);
    }

    @Override
    protected List<String> generateRooms() {
        return List.of("Дзеркальна галерея", "Морозна вежа");
    }

    @Override
    protected Boss createBoss() {
        return new Boss("Крижана королева", "викликає хуртовину");
    }

    @Override
    protected void handleTraps(Hero hero, String room) {
        log("Пастки (крижані): слизька підлога і бурульки, " + hero.getName() + " ухиляється");
    }
}
