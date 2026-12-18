package gradebook;

import java.util.List;

/**
 * Результат проверки: типизированный статус, флаг успеха и сообщения для вывода.
 */
public class CheckResult {
    private final boolean passed;
    private final CheckStatus status;
    private final List<String> messages;

    /**
     * Создаёт результат проверки.
     *
     * @param passed   успешна ли проверка
     * @param status   типизированный статус проверки
     * @param messages сообщения для вывода пользователю
     */
    public CheckResult(boolean passed, CheckStatus status, List<String> messages) {
        this.passed = passed;
        this.status = status;
        this.messages = List.copyOf(messages);
    }

    public boolean isPassed() {
        return passed;
    }

    public CheckStatus getStatus() {
        return status;
    }

    public List<String> getMessages() {
        return messages;
    }
}