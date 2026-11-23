package flyweight;

import java.util.ArrayList;
import java.util.List;

/** Ігрова локація, що містить об'єкти рослинності. */
public class Location {
    private final String name;
    private final List<VegetationObject> objects = new ArrayList<>();

    public Location(String name) { this.name = name; }

    public String getName() { return name; }

    public void plant(String typeName, double x, double y, double scale, int rotation) {
        VegetationType type = VegetationTypeFactory.getType(typeName);
        objects.add(new VegetationObject(type, x, y, scale, rotation));
    }

    public List<VegetationObject> getObjects() { return objects; }
}
