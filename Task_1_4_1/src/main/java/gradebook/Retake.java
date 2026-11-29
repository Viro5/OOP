package gradebook;

/**
 * Класс, представляющий пересдачу предмета.
 *
 * @param subjectName название предмета
 * @param semester    семестр
 * @param oldGrade    предыдущая оценка
 * @param newGrade    новая оценка
 */
public record Retake(String subjectName, int semester, Grade oldGrade, Grade newGrade) {

    @Override
    public String toString() {
        return "Retake for '" + subjectName + "' (" + semester + " semester): "
                + oldGrade + " -> " + newGrade;
    }
}