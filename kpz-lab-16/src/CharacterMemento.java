/**
 * Memento: "вузький" інтерфейс знімка стану.
 * Сторонні класи бачать лише опис збереження і не мають доступу до стану.
 */
public interface CharacterMemento {
    String getDescription();
}
