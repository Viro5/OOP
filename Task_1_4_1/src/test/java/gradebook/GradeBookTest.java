package gradebook;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {
    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook();
        gradeBook.setCurrentSemester(5);
        gradeBook.setPaidEducation(true);
    }

    @Test
    void testAverageScore() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("Physics", ControlType.EXAM, 1, Grade.GOOD));
        gradeBook.addRecord(new SubjectRecord("PE", ControlType.PASS, 1, Grade.PASS));

        AverageScoreResult result = gradeBook.calculateAverageScore();
        Assertions.assertEquals(4.5, result.getAverageScore(), 0.001);
        Assertions.assertTrue(result.getMessages().isEmpty());
    }

    @Test
    void testTransferToBudgetWithRetake() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 5, Grade.SATISFACTORY));
        gradeBook.processRetake("Math", 5, Grade.EXCELLENT);

        CheckResult result = gradeBook.canTransferToBudget();
        Assertions.assertTrue(result.isPassed());
        Assertions.assertEquals(CheckStatus.TRANSFER_POSSIBLE, result.getStatus());
        // Проверяем, что появилось предупреждение о пересдаче
        Assertions.assertTrue(result.getMessages().stream()
                .anyMatch(m -> m.contains("Retakes exist")));
    }

    @Test
    void testTransferToBudgetNotApplicable() {
        gradeBook.setPaidEducation(false);

        CheckResult result = gradeBook.canTransferToBudget();
        Assertions.assertFalse(result.isPassed());
        Assertions.assertEquals(CheckStatus.TRANSFER_NOT_APPLICABLE, result.getStatus());
    }

    @Test
    void testTransferToBudgetDeniedSatisfactory() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 5, Grade.SATISFACTORY));

        CheckResult result = gradeBook.canTransferToBudget();
        Assertions.assertFalse(result.isPassed());
        Assertions.assertEquals(CheckStatus.TRANSFER_DENIED_SATISFACTORY, result.getStatus());
    }

    @Test
    void testRedDiploma() {
        gradeBook.addRecord(new SubjectRecord("A", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("B", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("C", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("D", ControlType.EXAM, 1, Grade.GOOD));
        gradeBook.addRecord(new SubjectRecord("VKR", ControlType.VKR, 8, Grade.EXCELLENT));

        CheckResult result = gradeBook.canGetRedDiploma();
        Assertions.assertTrue(result.isPassed());
        Assertions.assertEquals(CheckStatus.RED_DIPLOMA_POSSIBLE, result.getStatus());
    }

    @Test
    void testNoRedDiplomaDueToSatisfactory() {
        gradeBook.addRecord(new SubjectRecord("A", ControlType.EXAM, 1, Grade.SATISFACTORY));
        gradeBook.addRecord(new SubjectRecord("VKR", ControlType.VKR, 8, Grade.EXCELLENT));

        CheckResult result = gradeBook.canGetRedDiploma();
        Assertions.assertFalse(result.isPassed());
        Assertions.assertEquals(CheckStatus.RED_DIPLOMA_DENIED_SATISFACTORY, result.getStatus());
    }

    @Test
    void testNoRedDiplomaDueToNoGrades() {
        CheckResult result = gradeBook.canGetRedDiploma();
        Assertions.assertFalse(result.isPassed());
        Assertions.assertEquals(CheckStatus.RED_DIPLOMA_DENIED_NO_GRADES, result.getStatus());
    }

    @Test
    void testIncreasedScholarship() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 5, Grade.EXCELLENT));
        Assertions.assertTrue(gradeBook.canGetIncreasedScholarship().isPassed());
        Assertions.assertEquals(CheckStatus.SCHOLARSHIP_POSSIBLE,
                gradeBook.canGetIncreasedScholarship().getStatus());

        gradeBook.addRecord(new SubjectRecord("Physics", ControlType.EXAM, 5, Grade.SATISFACTORY));
        CheckResult denied = gradeBook.canGetIncreasedScholarship();
        Assertions.assertFalse(denied.isPassed());
        Assertions.assertEquals(CheckStatus.SCHOLARSHIP_DENIED_BAD_GRADES, denied.getStatus());
    }
}