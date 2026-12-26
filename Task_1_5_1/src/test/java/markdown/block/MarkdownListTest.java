package markdown.block;

import markdown.inline.Text;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;






class MarkdownListTest {
    @Test void serializesOrderedAndUnorderedLists() {
        MarkdownList unordered = new MarkdownList.Builder()
                .addItem("one").addItem(new Text.Bold("two")).build();
        assertEquals("- one\n- **two**", unordered.toMarkdown());

        MarkdownList ordered = new MarkdownList.Builder()
                .ordered().addItem("one").addItem("two").build();
        assertEquals("1. one\n2. two", ordered.toMarkdown());
    }

    @Test void equalityIncludesOrderTypeAndItems() {
        MarkdownList a = new MarkdownList.Builder().addItem("x").build();
        MarkdownList b = new MarkdownList.Builder().addItem("x").build();
        MarkdownList c = new MarkdownList.Builder().ordered().addItem("x").build();
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}
