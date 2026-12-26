package markdown.block;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;





class TaskTest {
    @Test void serializesCompletedAndPendingTasks() {
        assertEquals("- [x] Done", new Task("Done", true).toMarkdown());
        assertEquals("- [ ] Todo", new Task("Todo", false).toMarkdown());
    }

    @Test void equalityIncludesCompletionState() {
        assertEquals(new Task("x", true), new Task("x", true));
        assertNotEquals(new Task("x", true), new Task("x", false));
    }
}
