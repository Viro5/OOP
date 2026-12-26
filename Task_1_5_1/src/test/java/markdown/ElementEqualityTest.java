package markdown;

import markdown.block.Heading;
import markdown.inline.Text;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;







class ElementEqualityTest {
    @Test void differentElementTypesAreNotEqual() {
        Element text = new Text("same");
        Element heading = new Heading(1, "same");
        assertNotEquals(text, heading);
        assertNotEquals(heading, text);
    }

    @Test void toStringDelegatesToMarkdownSerialization() {
        Element element = new Heading(2, "Title");
        assertEquals("## Title", element.toString());
        assertEquals(element.toMarkdown(), element.toString());
    }
}
