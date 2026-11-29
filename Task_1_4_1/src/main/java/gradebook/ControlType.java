package gradebook;

/**
 * Вид контроля согласно учебному плану.
 */
public enum ControlType {
    /** Задание. */
    ASSIGNMENT,
    /** Контрольная. */
    TEST,
    /** Коллоквиум. */
    COLLOQUIUM,
    /** Экзамен. */
    EXAM,
    /** Дифференцированный зачет. */
    DIFF_PASS,
    /** Зачет. */
    PASS,
    /** Защита отчета по практике. */
    PRACTICE,
    /** Защита ВКР. */
    VKR
}