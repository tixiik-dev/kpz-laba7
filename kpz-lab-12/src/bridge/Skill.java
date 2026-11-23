package bridge;

import java.util.List;

/** Abstraction: вид уміння (як застосовується). Стихія підключається через міст. */
public abstract class Skill {
    protected final Element element;

    protected Skill(Element element) {
        this.element = element;
    }

    public abstract String getName();

    public abstract void use(String caster, List<String> targets);
}
