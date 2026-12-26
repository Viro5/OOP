package markdown.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import markdown.Element;






/**
 * Упорядоченный или неупорядоченный Markdown-список.
 */
public class MarkdownList extends Element {
    private final List<Element> items;
    private final boolean ordered;

    private MarkdownList(Builder builder) {
        this.items = Collections.unmodifiableList(new ArrayList<>(builder.items));
        this.ordered = builder.ordered;
    }

    @Override
    public String toMarkdown() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                result.append('\n');
            }
            result.append(ordered ? (i + 1) + ". " : "- ");
            result.append(items.get(i).toMarkdown());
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
        MarkdownList that = (MarkdownList) other;
        return ordered == that.ordered && items.equals(that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, ordered);
    }

    /** Builder для списков. */
    public static class Builder {
        private final List<Element> items = new ArrayList<>();
        private boolean ordered;

        /** Выбирает нумерованный список. */
        public Builder ordered() {
            ordered = true;
            return this;
        }

        /** Выбирает маркированный список. */
        public Builder unordered() {
            ordered = false;
            return this;
        }

        /** Добавляет элемент списка. */
        public Builder addItem(Element item) {
            items.add(Objects.requireNonNull(item, "item"));
            return this;
        }

        /** Добавляет обычный текстовый элемент. */
        public Builder addItem(String item) {
            return addItem(new markdown.inline.Text(item));
        }

        /** Создаёт список. */
        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }
}