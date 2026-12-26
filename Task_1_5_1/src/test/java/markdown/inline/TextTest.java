package markdown.inline;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;






class TextTest {
    @Test void serializesAllTextFormats() {
        assertEquals("hello", new Text("hello").toMarkdown());
        assertEquals("**hello**", new Text.Bold("hello").toMarkdown());
        assertEquals("*hello*", new Text.Italic("hello").toMarkdown());
        assertEquals("~~hello~~", new Text.Strikethrough("hello").toMarkdown());
        assertEquals("`hello`", new Text.InlineCode("hello").toMarkdown());
    }

    @Test void equalityIncludesConcreteFormat() {
        assertEquals(new Text.Bold("x"), new Text.Bold("x"));
        assertNotEquals(new Text.Bold("x"), new Text("x"));
        assertEquals(new Text.Bold("x").hashCode(), new Text.Bold("x").hashCode());
    }

    @Test void rejectsNullContent() {
        assertThrows(NullPointerException.class, () -> new Text(null));
    }
}
