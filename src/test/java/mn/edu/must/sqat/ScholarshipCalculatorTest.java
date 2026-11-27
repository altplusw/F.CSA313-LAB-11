package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    @Test
    void letterGrade_returnsExpectedGrade() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    @Test
    void gpa_returnsExpectedAverage() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}));
        assertEquals(1.5, calc.gpa(new double[]{75, 65}));
        assertEquals(0.0, calc.gpa(new double[]{40}));
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_returnsExpectedPercent() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    @ParameterizedTest
    @CsvSource({
        "100,A", "90,A", "89.99,B", "80,B", "79.99,C",
        "70,C", "69.99,D", "60,D", "59.99,F", "0,F"
    })
    void letterGrade_acceptsBoundaries(double score, String grade) {
        assertEquals(grade, calc.letterGrade(score));
    }

    @ParameterizedTest
    @CsvSource({"95,4.0", "85,3.0", "75,2.0", "65,1.0", "40,0.0"})
    void gpa_mapsEveryGrade(double score, double points) {
        assertEquals(points, calc.gpa(new double[]{score}));
    }

    @Test
    void scholarship_fullAwardAtExactCutoffs() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
    }

    @ParameterizedTest
    @CsvSource({
        "3.79,15,70", "3.8,14,70", "3.4,12,70", "3.39,12,50",
        "3.4,11,50", "3.0,0,50", "2.99,0,0", "0.0,0,0", "4.0,15,100"
    })
    void scholarship_acceptsBoundaries(double gpa, int credits, int percent) {
        assertEquals(percent, calc.scholarship(gpa, credits, false));
    }

    @Test
    void scholarship_rejectsNegativeGpa() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 15, false));
    }
}
