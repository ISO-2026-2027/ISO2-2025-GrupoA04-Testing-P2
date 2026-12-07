package es.uclm.iso2.becas;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScholarshipEvaluatorTest {

    private final ScholarshipEvaluator evaluator = new ScholarshipEvaluator();

    @DisplayName("Expected scholarship for the P2 design cases")
    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            EU-13, 8.5, 14999.99, 50.01, 0, 2147483647, EXCELLENCE
            EU-14+PW-14, 9, 15000, 50, 33, 3, EXCELLENCE
            EU-15, 10, 20000, 51, 32, 2, EXCELLENCE
            PW-01+DC-10, 4, 10000, 50, 32, 3, NONE
            PW-02, 4, 15000, 50, 33, 3, NONE
            PW-03, 4, 20000, 50, 32, 2, NONE
            PW-04, 4, 30000, 51, 33, 2, NONE
            PW-05+DC-09, 5, 10000, 51, 32, 3, LARGE_FAMILY
            PW-06+BV-10, 5, 15000, 50, 32, 3, NONE
            PW-07+DC-08+BV-02+BV-18, 5, 20000, 50, 33, 2, INCLUSION
            PW-08, 5, 30000, 51, 32, 3, NONE
            PW-09, 7, 10000, 51, 33, 3, RESIDENCE
            PW-10+DC-07, 7, 15000, 51, 32, 2, RESIDENCE
            PW-11, 7, 20000, 51, 32, 3, NONE
            PW-12, 7, 30000, 50, 32, 2, NONE
            PW-13+DC-06, 9, 10000, 51, 33, 2, EXCELLENCE
            PW-15, 9, 20000, 51, 32, 2, EXCELLENCE
            PW-16, 9, 30000, 50, 33, 2, INCLUSION
            BV-01, 4.99, 20000, 50, 33, 2, NONE
            BV-03, 4.99, 10000, 50, 32, 3, NONE
            BV-04+BV-20, 5, 10000, 50, 32, 3, LARGE_FAMILY
            BV-05, 6.49, 15000, 51, 32, 2, NONE
            BV-06, 6.5, 15000, 51, 32, 2, RESIDENCE
            BV-07, 8.49, 15000, 51, 32, 2, RESIDENCE
            BV-08, 8.5, 15000, 51, 32, 2, EXCELLENCE
            BV-09, 5, 14999.99, 50, 32, 3, LARGE_FAMILY
            BV-11, 7, 19999.99, 51, 32, 2, RESIDENCE
            BV-12, 7, 20000, 51, 32, 2, NONE
            BV-13, 9, 29999.99, 50, 32, 2, EXCELLENCE
            BV-14, 9, 30000, 50, 32, 2, NONE
            BV-15, 7, 15000, 50, 32, 2, NONE
            BV-16, 7, 15000, 50.01, 32, 2, RESIDENCE
            BV-17, 5, 20000, 50, 32, 2, NONE
            BV-19, 5, 10000, 50, 32, 2, NONE
            LV-01, 0, 15000, 50, 32, 2, NONE
            LV-02, 10, 15000, 50, 32, 2, EXCELLENCE
            LV-03, 7, 0, 50, 32, 2, NONE
            LV-04, 7, 15000, 0, 32, 2, NONE
            LV-05, 7, 15000, 50, 0, 2, NONE
            LV-06, 7, 15000, 50, 100, 2, INCLUSION
            LV-07, 7, 15000, 50, 32, 0, NONE
            EG-01, 8.45, 15000, 51, 32, 2, RESIDENCE
            EG-02, 5, 10000, 50, 33, 3, INCLUSION
            EG-03, 7, 15000, 50, 32, 2147483647, NONE
            """)
    void evaluatesDesignedCases(String caseId, double gpa, double income, double distance,
            int disability, int siblings, ScholarshipType expected) {
        Student student = new Student(gpa, income, distance, disability, siblings);
        assertEquals(expected, evaluator.evaluate(student), caseId);
    }

    @Test
    @DisplayName("EU-16 / DC-11 / PW and MC/DC: evaluate(null) is rejected")
    void rejectsAMissingStudent() {
        assertThrows(InvalidStudentDataException.class, () -> evaluator.evaluate(null));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            MC-01, 8.5, 29999.99, true
            MC-02, 8.49, 29999.99, false
            MC-03, 8.5, 30000, false
            """)
    void mcdcExcellence(String caseId, double gpa, double income, boolean expected) {
        Student student = new Student(gpa, income, 50, 0, 0);
        assertEquals(expected, evaluator.isExcellence(student), caseId);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            MC-04, 6.5, 19999.99, 50.01, true
            MC-05, 6.49, 19999.99, 50.01, false
            MC-06, 8.5, 19999.99, 50.01, false
            MC-07, 6.5, 20000, 50.01, false
            MC-08, 6.5, 19999.99, 50, false
            """)
    void mcdcResidence(String caseId, double gpa, double income, double distance, boolean expected) {
        Student student = new Student(gpa, income, distance, 0, 0);
        assertEquals(expected, evaluator.isResidence(student), caseId);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            MC-09, 5, 33, true
            MC-10, 5, 32, false
            MC-11, 4.99, 33, false
            """)
    void mcdcInclusion(String caseId, double gpa, int disability, boolean expected) {
        Student student = new Student(gpa, 30000, 50, disability, 0);
        assertEquals(expected, evaluator.isInclusion(student), caseId);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            MC-12, 5, 14999.99, 3, true
            MC-13, 4.99, 14999.99, 3, false
            MC-14, 5, 15000, 3, false
            MC-15, 5, 14999.99, 2, false
            """)
    void mcdcLargeFamily(String caseId, double gpa, double income, int siblings, boolean expected) {
        Student student = new Student(gpa, income, 50, 0, siblings);
        assertEquals(expected, evaluator.isLargeFamily(student), caseId);
    }
}
