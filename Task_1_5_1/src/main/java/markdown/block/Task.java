package markdown.block;

import java.util.Objects;
import markdown.Element;
import markdown.inline.Text;




/**
 * Элемент чек-листа Markdown.
 */
public class Task extends Element {
    private final Element description;
    private final boolean completed;

    /**
     * Создаёт задачу.
     *
     * @param description описание задачи
     * @param completed true, если задача выполнена
     */
    public Task(Element description, boolean completed) {
        this.description = Objects.requireNonNull(description, "description");
        this.completed = completed;
    }

    /** Создаёт задачу с текстовым описанием. */
    public Task(String description, boolean completed) {
        this(new Text(description), completed);
    }

    @Override
    public String toMarkdown() {
        return "- [" + (completed ? "x" : " ") + "] " + description.toMarkdown();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Task task = (Task) other;
        return completed == task.completed && description.equals(task.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, completed);
    }
}