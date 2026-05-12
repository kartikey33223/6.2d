package sit707_week6;

import static org.junit.Assert.*;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

    /*
     * Original template tests corrected with student details.
     * These tests are kept from task6_1P but fixed by adding real name and ID.
     */

    @Test
    public void testStudentNameIsNotEmpty() {
        String studentName = "Kartikey Sharma";
        assertNotNull(studentName);
        assertFalse(studentName.trim().isEmpty());
    }

    @Test
    public void testStudentIdIsNotEmpty() {
        String studentId = "s225138442";
        assertNotNull(studentId);
        assertFalse(studentId.trim().isEmpty());
    }

    /*
     * Right-BICEP: Right results
     * These tests check whether the function returns the correct expected output.
     */

    @Test
    public void testDangerousWindReturnsCancel() {
        assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(71.0, 2.0));
    }

    @Test
    public void testDangerousRainReturnsCancel() {
        assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 7.0));
    }

    @Test
    public void testDangerousCombinationReturnsCancel() {
        assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50.0, 5.0));
    }

    @Test
    public void testWarningWindReturnsWarn() {
        assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 2.0));
    }

    @Test
    public void testWarningRainReturnsWarn() {
        assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 5.0));
    }

    @Test
    public void testNormalWeatherReturnsAllClear() {
        assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
    }

    /*
     * Right-BICEP: Boundary conditions
     * These tests check values exactly on or near important limits.
     */

    @Test
    public void testBoundaryWindAtDangerLimitDoesNotCancel() {
        assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(70.0, 2.0));
    }

    @Test
    public void testBoundaryRainAtDangerLimitDoesNotCancel() {
        assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 6.0));
    }

    @Test
    public void testBoundaryWindJustAboveDangerLimitCancels() {
        assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 2.0));
    }

    @Test
    public void testBoundaryRainJustAboveDangerLimitCancels() {
        assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 6.1));
    }

    /*
     * Right-BICEP: Error conditions
     * These tests check invalid inputs.
     */

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeWindThrowsException() {
        WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeRainThrowsException() {
        WeatherAndMathUtils.weatherAdvice(20.0, -1.0);
    }

    /*
     * Extra Right-BICEP examples for math utility functions.
     */

    @Test
    public void testEvenNumber() {
        assertTrue(WeatherAndMathUtils.isEven(10));
    }

    @Test
    public void testOddNumber() {
        assertFalse(WeatherAndMathUtils.isEven(7));
    }

    @Test
    public void testZeroIsEvenBoundaryCase() {
        assertTrue(WeatherAndMathUtils.isEven(0));
    }

    @Test
    public void testTwoIsPrimeBoundaryCase() {
        assertTrue(WeatherAndMathUtils.isPrime(2));
    }

    @Test
    public void testThreeIsPrime() {
        assertTrue(WeatherAndMathUtils.isPrime(3));
    }

    @Test
    public void testFourIsNotPrime() {
        assertFalse(WeatherAndMathUtils.isPrime(4));
    }

    @Test
    public void testOneIsNotPrimeBoundaryCase() {
        assertFalse(WeatherAndMathUtils.isPrime(1));
    }

    @Test
    public void testNegativeNumberIsNotPrime() {
        assertFalse(WeatherAndMathUtils.isPrime(-5));
    }

    @Test
    public void testCompositeOddNumberIsNotPrime() {
        assertFalse(WeatherAndMathUtils.isPrime(9));
    }

    @Test
    public void testLargePrimeNumber() {
        assertTrue(WeatherAndMathUtils.isPrime(29));
    }
}