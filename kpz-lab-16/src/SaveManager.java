import java.util.HashMap;
import java.util.Map;

/** Caretaker: зберігає знімки у слотах, але не може читати чи змінювати їхній вміст. */
public class SaveManager {
    private static final String SOURCE = "SaveManager";
    private final Map<Integer, CharacterMemento> slots = new HashMap<>();

    public void saveToSlot(int slot, GameCharacter character) {
        CharacterMemento memento = character.save();
        slots.put(slot, memento);
        EventLog.log(SOURCE, "збережено у слот " + slot + " (" + memento.getDescription() + ")");
    }

    public void loadFromSlot(int slot, GameCharacter character) {
        CharacterMemento memento = slots.get(slot);
        if (memento == null) {
            EventLog.log(SOURCE, "слот " + slot + " порожній, відновлення неможливе");
            return;
        }
        EventLog.log(SOURCE, "завантаження слота " + slot + " (" + memento.getDescription() + ")");
        character.restore(memento);
    }
}
