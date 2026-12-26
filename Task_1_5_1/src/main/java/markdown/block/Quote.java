package markdown.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import markdown.Element;






/**
 * Блочная цитата Markdown.
 */
public class Quote extends Element {
    private final List<Element> content;

    /** Создаёт цитату из одного элемента. */
    public Quote(Element content) {
        this(Collections.singletonList(Objects.requireNonNull(content, "content")));
    }

    /** Создаёт цитату из нескольких элементов. */
    public Quote(List<Element> content) {
        this.content = Collections.unmodifiableList(new ArrayList<>(content));
    }

    @Override
    public String toMarkdown() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < content.size(); i++) {
            if (i > 0) {
                result.append('\n');
            }
            String[] lines = content.get(i).toMarkdown().split("\\n", -1);
            for (int j = 0; j < lines.length; j++) {
                if (j > 0) {
                    result.append('\n');
                }
                result.append("> ").append(lines[j]);
            }
        }
        return result.toString();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Quote quote = (Quote) other;
        return content.equals(quote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}