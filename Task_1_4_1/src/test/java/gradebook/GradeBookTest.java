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
    void testAverageScoreAndRetakes() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("Physics", ControlType.EXAM, 1, Grade.GOOD));

        String res1 = gradeBook.calculateAverageScore();
        Assertions.assertTrue(res1.contains("Average score: 4.50"));
        Assertions.assertTrue(res1.contains("No retakes found"));

        gradeBook.processRetake("Physics", 1, Grade.EXCELLENT);
        String res2 = gradeBook.calculateAverageScore();
        Assertions.assertTrue(res2.contains("Average score: 5.00"));
        Assertions.assertTrue(res2.contains("Retakes found"));
        Assertions.assertTrue(res2.contains("Physics (1 sem): GOOD->EXCELLENT"));
    }

    @Test
    void testTransferToBudget() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 5, Grade.EXCELLENT));

        String res1 = gradeBook.canTransferToBudget();
        Assertions.assertTrue(res1.contains("Transfer possible. No retakes found."));

        gradeBook.processRetake("Math", 5, Grade.EXCELLENT);
        String res2 = gradeBook.canTransferToBudget();
        Assertions.assertTrue(res2.contains("Transfer possible, BUT retakes exist"));
    }

    @Test
    void testRedDiploma() {
        gradeBook.addRecord(new SubjectRecord("A", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("B", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("C", ControlType.EXAM, 1, Grade.EXCELLENT));
        gradeBook.addRecord(new SubjectRecord("D", ControlType.EXAM, 1, Grade.GOOD));
        gradeBook.addRecord(new SubjectRecord("VKR", ControlType.VKR, 8, Grade.EXCELLENT));

        String res = gradeBook.canGetRedDiploma();
        Assertions.assertTrue(res.contains("Red diploma possible. No retakes found."));
    }

    @Test
    void testIncreasedScholarship() {
        gradeBook.addRecord(new SubjectRecord("Math", ControlType.EXAM, 5, Grade.EXCELLENT));

        String res = gradeBook.canGetIncreasedScholarship();
        Assertions.assertTrue(res.contains("Increased scholarship possible. No retakes found."));
    }

    @Test
    void testRetakeToString() {
        Retake retake = new Retake("Math", 5, Grade.SATISFACTORY, Grade.EXCELLENT);
        Assertions.assertEquals("Retake for 'Math' (5 semester): SATISFACTORY -> EXCELLENT",
                retake.toString());
    }
}