package gradebook;

import java.util.List;

/**
 * Результат расчёта среднего балла.
 */
public class AverageScoreResult {
    private final double averageScore;
    private final List<String> messages;

    public AverageScoreResult(double averageScore, List<String> messages) {
        this.averageScore = averageScore;
        this.messages = List.copyOf(messages);
    }

    public double getAverageScore() {
        return averageScore;
    }

    public List<String> getMessages() {
        return messages;
    }
}