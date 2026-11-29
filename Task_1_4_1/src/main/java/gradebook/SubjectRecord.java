package gradebook;

/**
 * Одна дисциплина в зачетной книжке.
 */
public class SubjectRecord {
    private final String subjectName;
    private final ControlType controlType;
    private final int semester;
    private Grade grade;

    /**
     * Конструктор записи.
     *
     * @param subjectName название предмета
     * @param controlType вид контроля
     * @param semester семестр
     * @param grade оценка
     */
    public SubjectRecord(String subjectName, ControlType controlType, int semester, Grade grade) {
        this.subjectName = subjectName;
        this.controlType = controlType;
        this.semester = semester;
        this.grade = grade;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public ControlType getControlType() {
        return controlType;
    }

    public int getSemester() {
        return semester;
    }

    public Grade getGrade() {
        return grade;
    }

    /**
     * Установить оценку.
     *
     * @param grade новая оценка
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}