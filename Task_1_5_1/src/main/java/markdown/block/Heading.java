package markdown.block;

import java.util.Objects;
import markdown.Element;
import markdown.inline.Text;




/**
 * Заголовок Markdown уровней от 1 до 6.
 */
public class Heading extends Element {
    private final int level;
    private final Element content;

    /**
     * Создаёт заголовок.
     *
     * @param level уровень от 1 до 6
     * @param content содержимое заголовка
     */
    public Heading(int level, Element content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Heading level must be between 1 and 6");
        }
        this.level = level;
        this.content = Objects.requireNonNull(content, "content");
    }

    /** Создаёт заголовок с обычным текстом. */
    public Heading(int level, String content) {
        this(level, new Text(content));
    }

    @Override
    public String toMarkdown() {
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < level; i++) {
            prefix.append('#');
        }
        return prefix + " " + content.toMarkdown();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Heading heading = (Heading) other;
        return level == heading.level && content.equals(heading.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }
}