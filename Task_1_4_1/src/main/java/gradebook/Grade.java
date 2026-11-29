package gradebook;

/**
 * Оценки и их числовые эквиваленты.
 */
public enum Grade {
    /** Отлично. */ EXCELLENT(5),
    /** Хорошо. */ GOOD(4),
    /** Удовлетворительно. */ SATISFACTORY(3),
    /** Неудовлетворительно. */ UNSATISFACTORY(2),
    /** Зачет. */ PASS(0),
    /** Незачет. */ FAIL(0),
    /** Нет оценки. */ NONE(0);

    private final int numericValue;

    Grade(int numericValue) {
        this.numericValue = numericValue;
    }

    /**
     * Получить числовое значение оценки.
     *
     * @return число от 2 до 5 или 0 для зачетов
     */
    public int getNumericValue() {
        return numericValue;
    }
}