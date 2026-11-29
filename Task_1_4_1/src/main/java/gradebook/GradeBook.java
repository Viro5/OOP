package gradebook;

import java.util.ArrayList;
import java.util.List;

/**
 * Электронная зачетная книжка.
 */
public class GradeBook {
    private final List<SubjectRecord> records = new ArrayList<>();
    private final List<Retake> retakes = new ArrayList<>();
    private int currentSemester = 1;
    private boolean isPaidEducation = true;

    public void addRecord(SubjectRecord record) {
        records.add(record);
    }

    /**
     * Оформить пересдачу.
     *
     * @param subjectName название предмета
     * @param semester    семестр
     * @param newGrade    новая оценка
     */
    public void processRetake(String subjectName, int semester, Grade newGrade) {
        for (SubjectRecord record : records) {
            if (record.getSubjectName().equals(subjectName) && record.getSemester() == semester) {
                Grade oldGrade = record.getGrade();
                record.setGrade(newGrade);
                retakes.add(new Retake(subjectName, semester, oldGrade, newGrade));
                return;
            }
        }
    }

    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
    }

    public void setPaidEducation(boolean paidEducation) {
        this.isPaidEducation = paidEducation;
    }

    private String getRetakesInfo() {
        if (retakes.isEmpty()) {
            return "No retakes found.";
        }
        StringBuilder sb = new StringBuilder("Retakes found: ");
        for (Retake r : retakes) {
            sb.append(String.format("%s (%d sem): %s->%s. ",
                    r.subjectName(), r.semester(), r.oldGrade(), r.newGrade()));
        }
        sb.append("A responsible person should review them manually.");
        return sb.toString();
    }

    /**
     * Текущий средний балл.
     *
     * @return строка с результатом
     */
    public String calculateAverageScore() {
        double sum = 0;
        int count = 0;
        for (SubjectRecord record : records) {
            if (record.getGrade().getNumericValue() > 0) {
                sum += record.getGrade().getNumericValue();
                count++;
            }
        }
        double avg = count == 0 ? 0 : sum / count;
        return String.format(java.util.Locale.US, "Average score: %.2f. %s", avg, getRetakesInfo());
    }

    /**
     * Возможность перевода на бюджет.
     *
     * @return строка с результатом
     */
    public String canTransferToBudget() {
        if (!isPaidEducation) {
            return "Transfer is not applicable (already on budget).";
        }

        int lastSession = currentSemester;
        int prevSession = currentSemester - 1;

        for (SubjectRecord record : records) {
            if (record.getControlType() == ControlType.EXAM
                    && (record.getSemester() == lastSession
                    || record.getSemester() == prevSession)) {
                if (record.getGrade() == Grade.SATISFACTORY) {
                    return "Transfer denied: there is a satisfactory grade in exams.";
                }
            }
        }

        if (retakes.isEmpty()) {
            return "Transfer possible. No retakes found.";
        } else {
            return "Transfer possible, BUT retakes exist. " + getRetakesInfo();
        }
    }

    /**
     * Прогноз на красный диплом.
     *
     * @return строка с результатом
     */
    public String canGetRedDiploma() {
        int total = 0;
        long excellentCount = 0;

        for (SubjectRecord record : records) {
            if (record.getGrade() == Grade.NONE) {
                continue;
            }
            Grade grade = record.getGrade();
            if (grade == Grade.SATISFACTORY) {
                return "Red diploma denied: there is a satisfactory grade.";
            }
            if (grade == Grade.EXCELLENT) {
                excellentCount++;
            }
            total++;
        }

        if (total == 0) {
            return "Red diploma denied: no grades.";
        }

        double excellentPercent = (double) excellentCount / total * 100;
        if (excellentPercent < 75.0) {
            return String.format(java.util.Locale.US,
                    "Red diploma denied: only %.1f%% of excellent grades.", excellentPercent);
        }

        boolean hasExcellentVkr = records.stream()
                .anyMatch(r -> r.getControlType() == ControlType.VKR
                        && r.getGrade() == Grade.EXCELLENT);
        if (!hasExcellentVkr) {
            return "Red diploma denied: VKR is not excellent or missing.";
        }

        if (retakes.isEmpty()) {
            return "Red diploma possible. No retakes found.";
        } else {
            return "Red diploma possible, BUT retakes exist. " + getRetakesInfo();
        }
    }

    /**
     * Повышенная стипендия.
     *
     * @return строка с результатом
     */
    public String canGetIncreasedScholarship() {
        boolean hasCurrentSemesterGrades = false;
        for (SubjectRecord record : records) {
            if (record.getSemester() == currentSemester) {
                hasCurrentSemesterGrades = true;
                Grade grade = record.getGrade();
                if (grade == Grade.SATISFACTORY
                        || grade == Grade.UNSATISFACTORY
                        || grade == Grade.FAIL) {
                    return "Increased scholarship denied: bad grades in current semester.";
                }
            }
        }

        if (!hasCurrentSemesterGrades) {
            return "Increased scholarship denied: no grades in current semester.";
        }

        if (retakes.isEmpty()) {
            return "Increased scholarship possible. No retakes found.";
        } else {
            return "Increased scholarship possible, BUT retakes exist. " + getRetakesInfo();
        }
    }
}