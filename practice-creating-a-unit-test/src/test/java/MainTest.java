import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
//    Step 2: Evaluate your unit test using the checklist provided below.
//            Use this checklist to assess the quality of your test. Copy this checklist into your
//              code as a comment and ensure that you go through it to make sure the unit test is
//              of high quality.
//    The test class mirrors the name of the class being tested (with Test at the
//            end) - yes
//    The test method name clearly describes what is being tested - yes
//    The test can run independently and doesn’t rely on other tests - yes
//    There is at least one test for the normal (“happy path”) case - yes
//    There is at least one test for an edge case or unusual input - yes
//    The test uses appropriate assertions to verify behavior - yes

    @Test
    public void testAddMultipleNumbers() {
        int result = Main.calculateTotal(4, 6, 2, 8, 6);
        assertEquals(26, result, "The total should equal 26. instead it equals: " + result);
    }

    @Test
    public void testAddNoInput() {
        int result = Main.calculateTotal();
        assertEquals(0, result, "Without intput, the result is 0");
    }

    @Test
    public void testAddNegativeBumbers() {
        int result = Main.calculateTotal(-70, 6, 23, -100);
        assertEquals(-141, result, "The math is correct with negative numbers.");
    }

    @Test
    public void testAddWithArray() {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};
        int result = Main.calculateTotal(numbers);
        assertEquals(28, result, "An array with numbers is expected.");
    }

    @Test
    public void testAddMaxInt() {
        assertThrows(ArithmeticException.class,
                () -> Main.calculateTotal(Integer.MAX_VALUE, 1),
                "Exceeded maximum value of an Integer.");
    }

}
