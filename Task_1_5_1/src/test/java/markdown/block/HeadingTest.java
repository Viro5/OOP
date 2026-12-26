package markdown.block;

import markdown.inline.Text;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;







class HeadingTest {
    @Test void serializesHeadingLevelsAndInlineContent() {
        assertEquals("# Title", new Heading(1, "Title").toMarkdown());
        assertEquals("### **Title**", new Heading(3, new Text.Bold("Title")).toMarkdown());
    }

    @Test void equalityAndValidation() {
        assertEquals(new Heading(2, "A"), new Heading(2, "A"));
        assertNotEquals(new Heading(2, "A"), new Heading(3, "A"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "bad"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "bad"));
    }
}
