package markdown;

/**
 * Базовый тип всех элементов Markdown-документа.
 *
 * <p>Каждый элемент умеет сериализовать себя в Markdown и сравниваться
 * с другим элементом по своему содержимому.</p>
 */
public abstract class Element {
    /**
     * Возвращает Markdown-представление элемента.
     *
     * @return сериализованный Markdown
     */
    public abstract String toMarkdown();

    /**
     * Возвращает Markdown-представление элемента.
     *
     * @return сериализованный Markdown
     */
    @Override
    public final String toString() {
        return toMarkdown();
    }
}
