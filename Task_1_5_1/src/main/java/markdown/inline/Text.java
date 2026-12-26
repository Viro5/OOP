package markdown.inline;

import java.util.Objects;
import markdown.Element;



/**
 * Обычный текст и inline-форматирования Markdown.
 */
public class Text extends Element {
    private final String content;

    /**
     * Создаёт обычный текст.
     *
     * @param content содержимое текста
     */
    public Text(String content) {
        this.content = Objects.requireNonNull(content, "content");
    }

    /**
     * Возвращает исходное содержимое без Markdown-разметки.
     *
     * @return содержимое
     */
    public String getContent() {
        return content;
    }

    @Override
    public String toMarkdown() {
        return content;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Text text = (Text) other;
        return content.equals(text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

    /** Жирный текст: **text**. */
    public static class Bold extends Text {
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "**" + getContent() + "**";
        }
    }

    /** Курсивный текст: *text*. */
    public static class Italic extends Text {
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "*" + getContent() + "*";
        }
    }

    /** Зачёркнутый текст: ~~text~~. */
    public static class Strikethrough extends Text {
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "~~" + getContent() + "~~";
        }
    }

    /** Однострочный код: `code`. */
    public static class InlineCode extends Text {
        public InlineCode(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "`" + getContent() + "`";
        }
    }
}