package markdown.inline;

import java.util.Objects;
import markdown.Element;



/**
 * Inline-изображение Markdown.
 */
public class Image extends Element {
    private final String alternativeText;
    private final String url;

    /**
     * Создаёт изображение.
     *
     * @param alternativeText альтернативный текст
     * @param url адрес изображения
     */
    public Image(String alternativeText, String url) {
        this.alternativeText = Objects.requireNonNull(alternativeText, "alternativeText");
        this.url = Objects.requireNonNull(url, "url");
    }

    @Override
    public String toMarkdown() {
        return "![" + alternativeText + "](" + url + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Image image = (Image) other;
        return alternativeText.equals(image.alternativeText)
                && url.equals(image.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alternativeText, url);
    }
}