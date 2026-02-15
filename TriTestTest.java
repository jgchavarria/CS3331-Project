import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TriTestTest {
    private TriTest triTest;

    @BeforeEach
    void setUp() {
        // Initialize with default values, will be overridden in specific test cases
        triTest = new TriTest("0", "0", "0");
    }

    @AfterEach
    void tearDown() {
        triTest = null;
    }

    @Test
    void testEquilateralTriangle() {
        triTest = new TriTest("5", "5", "5");
        assertEquals("Equilateral", triTest.determineTriangleType());
    }

    @Test
    void testIsoscelesTriangle() {
        triTest = new TriTest("5", "5", "3");
        assertEquals("Isosceles", triTest.determineTriangleType());

        triTest = new TriTest("3", "5", "5");
        assertEquals("Isosceles", triTest.determineTriangleType());

        triTest = new TriTest("5", "3", "5");
        assertEquals("Isosceles", triTest.determineTriangleType());
    }

    @Test
    void testScaleneTriangle() {
        triTest = new TriTest("3", "4", "5");
        assertEquals("Scalene", triTest.determineTriangleType());
    }

    @Test
    void testInvalidTriangleSideSum() {
        triTest = new TriTest("1", "2", "3");
        assertTrue(triTest.determineTriangleType().contains("do not form a valid triangle"));

        triTest = new TriTest("2", "3", "6");
        assertTrue(triTest.determineTriangleType().contains("do not form a valid triangle"));
    }

    @Test
    void testNegativeSideLengths() {
        triTest = new TriTest("-1", "4", "5");
        assertTrue(triTest.determineTriangleType().contains("At least one length is less than 0"));

        triTest = new TriTest("3", "-4", "5");
        assertTrue(triTest.determineTriangleType().contains("At least one length is less than 0"));

        triTest = new TriTest("3", "4", "-5");
        assertTrue(triTest.determineTriangleType().contains("At least one length is less than 0"));
    }

    @Test
    void testNonNumericInput() {
        triTest = new TriTest("a", "4", "5");
        assertTrue(triTest.determineTriangleType().contains("Side 1 is not a number"));

        triTest = new TriTest("3", "b", "5");
        assertTrue(triTest.determineTriangleType().contains("Side 2 is not a number"));

        triTest = new TriTest("3", "4", "c");
        assertTrue(triTest.determineTriangleType().contains("Side 3 is not a number"));
    }

    @Test
    void testExcessiveTriangleSize() {
        triTest = new TriTest("500000", "500000", "500001");
        assertTrue(triTest.determineTriangleType().contains("too big"));
    }
}
