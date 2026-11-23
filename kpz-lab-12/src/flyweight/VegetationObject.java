package flyweight;

/**
 * Контекст: окремий об'єкт на мапі. Зберігає лише ЗОВНІШНІЙ стан
 * (координати, масштаб, поворот) і посилання на спільний вид.
 */
public class VegetationObject {
    private final double x;
    private final double y;
    private final double scale;
    private final int rotation;
    private final VegetationType type;

    public VegetationObject(VegetationType type, double x, double y,
                            double scale, int rotation) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.scale = scale;
        this.rotation = rotation;
    }

    public VegetationType getType() { return type; }

    public String describe() { return type.render(x, y, scale, rotation); }
}
