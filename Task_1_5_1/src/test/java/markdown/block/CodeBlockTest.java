package markdown.block;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;





class CodeBlockTest {
    @Test void serializesCodeAndLanguage() {
        CodeBlock block = new CodeBlock.Builder()
                .withLanguage("java").withCode("int x = 1;").build();
        assertEquals("```java\nint x = 1;\n```", block.toMarkdown());
    }

    @Test void equalityIncludesLanguageAndCode() {
        CodeBlock a = new CodeBlock.Builder().withCode("x").withLanguage("java").build();
        CodeBlock b = new CodeBlock.Builder().withCode("x").withLanguage("java").build();
        CodeBlock c = new CodeBlock.Builder().withCode("x").withLanguage("text").build();
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}
