package markdown.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import markdown.inline.Text;
import org.junit.jupiter.api.Test;

class TableTest {
    @Test void buildsAndSerializesTable() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .build();

        assertEquals(
                "| Index | Random |\n"
                        + "| -----: | ------ |\n"
                        + "|     1 | **8**  |\n"
                        + "|     2 | 2      |",
                table.toMarkdown());
    }

    @Test void appliesRowLimitToDataRows() {
        Table table = new Table.Builder().withRowLimit(1)
                .addRow("A").addRow("one").addRow("two").build();
        assertEquals("| A   |\n| --- |\n| one |", table.toMarkdown());
    }

    @Test void equalityAndHashCode() {
        Table a = new Table.Builder().withAlignments(Table.ALIGN_LEFT)
                .addRow("A").addRow("B").build();
        Table b = new Table.Builder().withAlignments(Table.ALIGN_LEFT)
                .addRow("A").addRow("B").build();
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new Table.Builder().withAlignments(Table.ALIGN_RIGHT)
                .addRow("A").addRow("B").build());
    }

    @Test void validatesRowsAndConfiguration() {
        assertThrows(IllegalStateException.class, () -> new Table.Builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withRowLimit(-1));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().addRow("A", "B").addRow("C"));
        assertThrows(IllegalStateException.class,
                () -> new Table.Builder().withAlignments(Table.ALIGN_LEFT)
                        .addRow("A", "B").build());
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withAlignments(99));
    }
}
