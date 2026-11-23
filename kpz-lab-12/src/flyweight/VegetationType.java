package flyweight;

/**
 * Flyweight: вид рослинності. Містить ВНУТРІШНІЙ (спільний) стан —
 * модель, текстуру й анімацію вітру. Незмінний (immutable).
 */
public final class VegetationType {
    private final String name;
    private final String model3d;
    private final String texture;
    private final String windAnimation;
    private final int sizeKb; // умовний розмір важких даних виду

    VegetationType(String name, String model3d, String texture,
                   String windAnimation, int sizeKb) {
        this.name = name;
        this.model3d = model3d;
        this.texture = texture;
        this.windAnimation = windAnimation;
        this.sizeKb = sizeKb;
    }

    public String getName() { return name; }

    public int getSizeKb() { return sizeKb; }

    /** Зовнішній (унікальний) стан передається параметрами, а не зберігається. */
    public String render(double x, double y, double scale, int rotation) {
        return name + " [модель=" + model3d + ", текстура=" + texture
                + ", анімація=" + windAnimation + "] у (" + x + "; " + y
                + "), масштаб " + scale + ", поворот " + rotation + "°";
    }
}
