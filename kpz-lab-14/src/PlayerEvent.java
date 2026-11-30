/**
 * Дані про дію гравця, які отримує кожен підписник.
 *
 * @param type       тип дії
 * @param playerName хто виконав дію
 * @param details    назва монстра, номер рівня або назва квесту
 */
public record PlayerEvent(PlayerActionType type, String playerName, String details) {
}
