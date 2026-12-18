package gradebook;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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

    /**
     * Вспомогательный метод для сбора предупреждений о пересдачах.
     */
    private List<String> getRetakesWarnings() {
        List<String> warnings = new ArrayList<>();
        if (!retakes.isEmpty()) {
            warnings.add("Retakes exist. A responsible person should review them manually:");
            for (Retake r : retakes) {
                warnings.add(String.format(" - %s (%d sem): %s->%s",
                        r.subjectName(), r.semester(), r.oldGrade(), r.newGrade()));
            }
        }
        return warnings;
    }

    /**
     * Текущий средний балл (через Stream API).
     */
    public AverageScoreResult calculateAverageScore() {
        double avg = records.stream()
                .map(SubjectRecord::getGrade)
                .filter(g -> g.getNumericValue() > 0)
                .mapToInt(Grade::getNumericValue)
                .average()
                .orElse(0.0);

        return new AverageScoreResult(avg, getRetakesWarnings());
    }

    /**
     * Возможность перевода на бюджет.
     */
    public CheckResult canTransferToBudget() {
        if (!isPaidEducation) {
            return new CheckResult(false, CheckStatus.TRANSFER_NOT_APPLICABLE,
                    List.of("Transfer is not applicable (already on budget)."));
        }

        int lastSession = currentSemester;
        int prevSession = currentSemester - 1;

        boolean hasSatisfactory = records.stream()
                .filter(r -> r.getControlType() == ControlType.EXAM)
                .filter(r -> r.getSemester() == lastSession || r.getSemester() == prevSession)
                .anyMatch(r -> r.getGrade() == Grade.SATISFACTORY);

        if (hasSatisfactory) {
            return new CheckResult(false, CheckStatus.TRANSFER_DENIED_SATISFACTORY,
                    List.of("Transfer denied: satisfactory grade in exams."));
        }

        List<String> messages = new ArrayList<>();
        messages.add("Transfer possible.");
        messages.addAll(getRetakesWarnings());
        return new CheckResult(true, CheckStatus.TRANSFER_POSSIBLE, messages);
    }

    /**
     * Прогноз на красный диплом.
     */
    public CheckResult canGetRedDiploma() {
        if (records.stream().anyMatch(r -> r.getGrade() == Grade.SATISFACTORY)) {
            return new CheckResult(false, CheckStatus.RED_DIPLOMA_DENIED_SATISFACTORY,
                    List.of("Red diploma denied: satisfactory grade found."));
        }

        List<SubjectRecord> gradedRecords = records.stream()
                .filter(r -> r.getGrade() != Grade.NONE)
                .toList();

        if (gradedRecords.isEmpty()) {
            return new CheckResult(false, CheckStatus.RED_DIPLOMA_DENIED_NO_GRADES,
                    List.of("Red diploma denied: no grades."));
        }

        long excellentCount = gradedRecords.stream()
                .filter(r -> r.getGrade() == Grade.EXCELLENT)
                .count();

        double excellentPercent = (double) excellentCount / gradedRecords.size() * 100;
        if (excellentPercent < 75.0) {
            return new CheckResult(false, CheckStatus.RED_DIPLOMA_DENIED_LOW_EXCELLENT_PERCENT,
                    List.of(String.format(
                            Locale.US,
                            "Red diploma denied: only %.1f%% of excellent grades.",
                            excellentPercent)));
        }

        boolean hasExcellentVkr = gradedRecords.stream()
                .anyMatch(r -> r.getControlType() == ControlType.VKR
                        && r.getGrade() == Grade.EXCELLENT);

        if (!hasExcellentVkr) {
            return new CheckResult(false, CheckStatus.RED_DIPLOMA_DENIED_VKR_NOT_EXCELLENT,
                    List.of("Red diploma denied: VKR is not excellent."));
        }

        List<String> messages = new ArrayList<>();
        messages.add("Red diploma possible.");
        messages.addAll(getRetakesWarnings());
        return new CheckResult(true, CheckStatus.RED_DIPLOMA_POSSIBLE, messages);
    }

    /**
     * Повышенная стипендия.
     */
    public CheckResult canGetIncreasedScholarship() {
        boolean hasCurrentSemesterGrades = records.stream()
                .anyMatch(r -> r.getSemester() == currentSemester);

        if (!hasCurrentSemesterGrades) {
            return new CheckResult(false, CheckStatus.SCHOLARSHIP_DENIED_NO_GRADES,
                    List.of("Scholarship denied: no grades this semester."));
        }

        boolean hasBadGrades = records.stream()
                .filter(r -> r.getSemester() == currentSemester)
                .anyMatch(r -> r.getGrade() == Grade.SATISFACTORY
                        || r.getGrade() == Grade.UNSATISFACTORY
                        || r.getGrade() == Grade.FAIL);

        if (hasBadGrades) {
            return new CheckResult(false, CheckStatus.SCHOLARSHIP_DENIED_BAD_GRADES,
                    List.of("Scholarship denied: bad grades this semester."));
        }

        List<String> messages = new ArrayList<>();
        messages.add("Scholarship possible.");
        messages.addAll(getRetakesWarnings());
        return new CheckResult(true, CheckStatus.SCHOLARSHIP_POSSIBLE, messages);
    }
}