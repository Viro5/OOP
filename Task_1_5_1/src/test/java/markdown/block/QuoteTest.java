package markdown.block;

import markdown.inline.Text;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;






class QuoteTest {
    @Test void serializesSingleAndMultilineQuotes() {
        assertEquals("> hello", new Quote(new Text("hello")).toMarkdown());
        assertEquals("> first\n> second",
                new Quote(java.util.Arrays.asList(new Text("first\nsecond"))).toMarkdown());
    }

    @Test void equality() {
        assertEquals(new Quote(new Text("x")), new Quote(new Text("x")));
        assertNotEquals(new Quote(new Text("x")), new Quote(new Text("y")));
    }
}
