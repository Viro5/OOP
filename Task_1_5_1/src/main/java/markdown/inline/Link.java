package markdown.inline;

import java.util.Objects;
import markdown.Element;



/**
 * Inline-ссылка Markdown.
 */
public class Link extends Element {
    private final Element label;
    private final String url;

    /**
     * Создаёт ссылку.
     *
     * @param label отображаемый элемент
     * @param url адрес ссылки
     */
    public Link(Element label, String url) {
        this.label = Objects.requireNonNull(label, "label");
        this.url = Objects.requireNonNull(url, "url");
    }

    /** Создаёт ссылку с текстовой подписью. */
    public Link(String label, String url) {
        this(new Text(label), url);
    }

    @Override
    public String toMarkdown() {
        return "[" + label.toMarkdown() + "](" + url + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Link link = (Link) other;
        return label.equals(link.label) && url.equals(link.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, url);
    }
}