package markdown.inline;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;





class LinkImageTest {
    @Test void linkSerializationAndEquality() {
        Link first = new Link(new Text.Bold("OpenAI"), "https://openai.com");
        assertEquals("[**OpenAI**](https://openai.com)", first.toMarkdown());
        assertEquals(first, new Link(new Text.Bold("OpenAI"), "https://openai.com"));
        assertNotEquals(first, new Link("OpenAI", "https://example.com"));
    }

    @Test void imageSerializationAndEquality() {
        Image image = new Image("logo", "logo.png");
        assertEquals("![logo](logo.png)", image.toMarkdown());
        assertEquals(image, new Image("logo", "logo.png"));
        assertNotEquals(image, new Image("other", "logo.png"));
    }
}
