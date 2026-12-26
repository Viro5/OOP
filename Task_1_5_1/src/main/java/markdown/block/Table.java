package markdown.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import markdown.Element;
import markdown.inline.Text;







/**
 * Markdown-таблица с поддержкой выравнивания и Builder.
 *
 * <p>Первая добавленная строка считается строкой заголовков.</p>
 */
public class Table extends Element {
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 1;
    public static final int ALIGN_CENTER = 2;

    private final int[] alignments;
    private final int rowLimit;
    private final List<List<Element>> rows;

    private Table(Builder builder) {
        this.alignments = builder.alignments.clone();
        this.rowLimit = builder.rowLimit;
        List<List<Element>> copy = new ArrayList<>();
        for (List<Element> row : builder.rows) {
            copy.add(Collections.unmodifiableList(new ArrayList<>(row)));
        }
        this.rows = Collections.unmodifiableList(copy);
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }

        int columns = rows.get(0).size();
        int[] widths = new int[columns];

        for (List<Element> row : rows) {
            for (int column = 0; column < columns; column++) {
                widths[column] = Math.max(widths[column],
                        Math.max(3, row.get(column).toMarkdown().length()));
            }
        }

        StringBuilder result = new StringBuilder();
        appendRow(result, rows.get(0), widths);
        result.append('\n');
        appendSeparator(result, widths);

        int displayedDataRows = Math.min(rows.size() - 1, rowLimit);
        for (int i = 0; i < displayedDataRows; i++) {
            result.append('\n');
            appendRow(result, rows.get(i + 1), widths);
        }
        return result.toString();
    }

    private void appendRow(StringBuilder result, List<Element> row, int[] widths) {
        result.append("| ");
        for (int column = 0; column < widths.length; column++) {
            if (column > 0) {
                result.append(" | ");
            }
            String value = row.get(column).toMarkdown();
            int padding = widths[column] - value.length();
            int alignment = alignmentFor(column);
            int left = alignment == ALIGN_RIGHT ? padding
                    : alignment == ALIGN_CENTER ? padding / 2 : 0;
            int right = padding - left;
            appendSpaces(result, left);
            result.append(value);
            appendSpaces(result, right);
        }
        result.append(" |");
    }

    private void appendSeparator(StringBuilder result, int[] widths) {
        result.append("|");
        for (int column = 0; column < widths.length; column++) {
            result.append(' ');
            int width = Math.max(3, widths[column]);
            int alignment = alignmentFor(column);
            if (alignment == ALIGN_CENTER) {
                result.append(':');
            }
            for (int i = 0; i < width; i++) {
                result.append('-');
            }
            if (alignment == ALIGN_RIGHT || alignment == ALIGN_CENTER) {
                result.append(':');
            }
            result.append(' ');
            result.append('|');
        }
    }

    private int alignmentFor(int column) {
        return column < alignments.length ? alignments[column] : ALIGN_LEFT;
    }

    private void appendSpaces(StringBuilder target, int count) {
        for (int i = 0; i < count; i++) {
            target.append(' ');
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Table table = (Table) other;
        if (rowLimit != table.rowLimit || !rows.equals(table.rows)
                || alignments.length != table.alignments.length) {
            return false;
        }
        for (int i = 0; i < alignments.length; i++) {
            if (alignments[i] != table.alignments[i]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(rowLimit, rows);
        return 31 * result + java.util.Arrays.hashCode(alignments);
    }

    /** Builder таблицы. */
    public static class Builder {
        private int[] alignments = new int[0];
        private int rowLimit = Integer.MAX_VALUE;
        private final List<List<Element>> rows = new ArrayList<>();

        /** Задаёт выравнивание колонок. */
        public Builder withAlignments(int... alignments) {
            Objects.requireNonNull(alignments, "alignments");
            for (int alignment : alignments) {
                if (alignment != ALIGN_LEFT && alignment != ALIGN_RIGHT
                        && alignment != ALIGN_CENTER) {
                    throw new IllegalArgumentException(
                            "Unknown column alignment: " + alignment);
                }
            }
            this.alignments = alignments.clone();
            return this;
        }

        /** Задаёт максимальное число строк данных, не считая заголовок. */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 0) {
                throw new IllegalArgumentException("rowLimit cannot be negative");
            }
            this.rowLimit = rowLimit;
            return this;
        }

        /** Добавляет строку; обычные объекты автоматически оборачиваются в Text. */
        public Builder addRow(Object... cells) {
            Objects.requireNonNull(cells, "cells");
            if (cells.length == 0) {
                throw new IllegalArgumentException("A row cannot be empty");
            }
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                if (cell == null) {
                    throw new IllegalArgumentException("Table cells cannot be null");
                }
                if (cell instanceof Element) {
                    row.add((Element) cell);
                } else {
                    row.add(new Text(String.valueOf(cell)));
                }
            }
            if (!rows.isEmpty() && row.size() != rows.get(0).size()) {
                throw new IllegalArgumentException(
                        "All table rows must have the same number of cells");
            }
            rows.add(row);
            return this;
        }

        /** Создаёт таблицу. */
        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("Table must contain a header row");
            }
            if (alignments.length > 0 && alignments.length != rows.get(0).size()) {
                throw new IllegalStateException(
                        "Number of alignments must match number of columns");
            }
            return new Table(this);
        }
    }
}