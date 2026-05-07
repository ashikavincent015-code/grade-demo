import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class gradetest {

    grade g = new grade();

    @Test
    void testGradeA() {
        assertEquals("Grade A", g.getGrade(95));
    }

    @Test
    void testGradeB() {
        assertEquals("Grade B", g.getGrade(80));
    }

    @Test
    void testGradeC() {
        assertEquals("Grade C", g.getGrade(60));
    }

    @Test
    void testFail() {
        assertEquals("Fail", g.getGrade(30));
    }
}