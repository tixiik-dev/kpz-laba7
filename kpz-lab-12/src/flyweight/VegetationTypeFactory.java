package flyweight;

import common.GameLog;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** FlyweightFactory: створює вид лише при першому запиті, далі повертає той самий об'єкт. */
public class VegetationTypeFactory {
    private static final Map<String, VegetationType> CACHE = new HashMap<>();

    private VegetationTypeFactory() {}

    public static VegetationType getType(String name) {
        VegetationType type = CACHE.get(name);
        if (type == null) {
            type = new VegetationType(name,
                    name + ".obj", name + "_tex.png", name + "_wind.anim", 2048);
            CACHE.put(name, type);
            GameLog.log("Фабрика видів", "створено новий вид «" + name
                    + "» (усього видів: " + CACHE.size() + ")");
        }
        return type;
    }

    public static int getCreatedCount() { return CACHE.size(); }

    public static Map<String, VegetationType> getAll() {
        return Collections.unmodifiableMap(CACHE);
    }
}
