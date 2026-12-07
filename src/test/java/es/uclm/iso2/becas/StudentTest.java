package es.uclm.iso2.becas;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentTest {

    @ParameterizedTest(name = "{0}")
    @CsvSource(textBlock = """
            EU-01, -0.01, 10000, 50, 32, 2, GPA
            EU-02, 10.01, 14999.99, 51, 33, 3, GPA
            EU-03, NaN, 15000, 50.01, 0, 0, GPA
            EU-04, 0, -0.01, 0, 100, 2, Family income
            EU-05, 4, NaN, 50, 32, 3, Family income
            EU-06, 4.99, Infinity, 51, 33, 0, Family income
            EU-07, 5, 19999.99, -0.01, 0, 2, Distance
            EU-08, 6.49, 20000, NaN, 100, 3, Distance
            EU-09, 6.5, 29999.99, -Infinity, 32, 0, Distance
            EU-10, 7, 30000, 50.01, -1, 2, Disability degree
            EU-11, 8.45, 0, 0, 101, 3, Disability degree
            EU-12, 8.49, 10000, 51, 33, -1, Number of siblings
            NG-01, -0.01, 15000, 50, 32, 2, GPA
            NG-02+DC-01, 10.01, 15000, 50, 32, 2, GPA
            NG-03, NaN, 15000, 50, 32, 2, GPA
            NG-04+DC-02, 7, -0.01, 50, 32, 2, Family income
            NG-05, 7, NaN, 50, 32, 2, Family income
            NG-06, 7, Infinity, 50, 32, 2, Family income
            NG-07+DC-03, 7, 15000, -0.01, 32, 2, Distance
            NG-08, 7, 15000, NaN, 32, 2, Distance
            NG-09, 7, 15000, -Infinity, 32, 2, Distance
            NG-10, 7, 15000, 50, -1, 2, Disability degree
            NG-11+DC-04, 7, 15000, 50, 101, 2, Disability degree
            NG-12+DC-05, 7, 15000, 50, 32, -1, Number of siblings
            """)
    void rejectsTheInvalidField(String caseId, double gpa, double income, double distance,
            int disability, int siblings, String invalidField) {
        InvalidStudentDataException error = assertThrows(InvalidStudentDataException.class,
                () -> new Student(gpa, income, distance, disability, siblings), caseId);
        assertTrue(error.getMessage().startsWith(invalidField), error::getMessage);
    }
}
