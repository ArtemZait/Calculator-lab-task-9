package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // basic case from the spec, 2 + 3
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // checking negative numbers, mixed signs and zero
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "-2, 5, 3",
            "2, -5, -3",
            "7, 0, 7",
            "0, 7, 7",
            "0, 0, 0"
    })
    void addIntegersNegativesAndZero(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // decimals, 0.1 + 0.2 is not exactly 0.3 so delta is needed
    @Test
    void addDecimalNumbers() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
        assertEquals(4.0, calculator.add(1.5, 2.5), DELTA);
        assertEquals(0.75, calculator.add(0.25, 0.5), DELTA);
    }

    // a + b should be the same as b + a
    @Test
    void addIsCommutative() {
        assertEquals(calculator.add(3.5, -8.25), calculator.add(-8.25, 3.5), DELTA);
    }

    // order matters, must be a - b and not b - a
    @Test
    void subtractUsesFirstMinusSecond() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.subtract(3.0, 5.0), DELTA);
    }

    // minus a negative number, zero and decimals
    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "-3, 5, -8",
            "3, -5, 8",
            "0, 4, -4",
            "4, 0, 4",
            "4, 4, 0",
            "2.5, 0.5, 2",
            "0.3, 0.1, 0.2"
    })
    void subtractVariousSigns(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // basic case from the spec, 3 * 4
    @Test
    void multiplyReturnsProductOfTwoPositiveNumbers() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
    }

    // all sign combinations, zero, one and decimals
    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "0, 5, 0",
            "-5, 0, 0",
            "1, 9, 9",
            "9, 1, 9",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiplySignsZeroOneAndDecimals(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // 7 / 2 must be 3.5, so no integer division
    @Test
    void divideReturnsNonIntegerQuotient() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
    }

    // exact results, 1/3, signs, zero as dividend and divisor smaller than 1
    @ParameterizedTest
    @CsvSource({
            "10, 2, 5",
            "2, 10, 0.2",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "9, -3, -3",
            "-9, -3, 3",
            "1, 0.5, 2",
            "0, 5, 0",
            "0, -5, 0",
            "8, 1, 8",
            "5, 5, 1"
    })
    void divideVariousValues(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // dividing by zero has no result so it should throw
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(-5, 0));
    }

    // 0 / 0 would be NaN in Java, but spec says it must throw
    @Test
    void divideZeroByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // very small divisor is still not zero, so no exception
    @Test
    void divideBySmallNonZeroNumberDoesNotThrow() {
        assertEquals(1000000.0, calculator.divide(1.0, 0.000001), 1e-6);
    }

    // basic case from the spec, 2^3
    @Test
    void powerReturnsBaseRaisedToPositiveExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    // exponent 1, decimal base and negative base (odd and even exponent)
    @ParameterizedTest
    @CsvSource({
            "2, 10, 1024",
            "2, 1, 2",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "-2, 1, -2",
            "0, 5, 0",
            "1, 100, 1",
            "-1, 99, -1",
            "-1, 100, 1",
            "10, 3, 1000"
    })
    void powerPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // anything to the power of 0 is 1
    @Test
    void powerWithExponentZeroReturnsOne() {
        assertEquals(1.0, calculator.power(5, 0), DELTA);
        assertEquals(1.0, calculator.power(-3, 0), DELTA);
        assertEquals(1.0, calculator.power(0.5, 0), DELTA);
    }

    // negative exponent means 1 / base^n
    @ParameterizedTest
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5",
            "-2, -2, 0.25",
            "4, -3, 0.015625",
            "0.5, -2, 4"
    })
    void powerNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // 0 to a negative power would be 1 / 0 so it should throw
    @Test
    void powerZeroToNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -2));
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -100));
    }

    // basic case from the spec, sqrt(16)
    @Test
    void sqrtOfPerfectSquare() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
    }

    // boundary values 0 and 1, not a perfect square and numbers smaller than 1
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 1",
            "4, 2",
            "2, 1.4142135623730951",
            "0.25, 0.5",
            "0.0001, 0.01",
            "1000000, 1000"
    })
    void sqrtVariousValues(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // negative number has no real root, also checking -1 and a very small negative
    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-0.0001));
    }

    // basic case from the spec, 5! = 120
    @Test
    void factorialOfFive() {
        assertEquals(120L, calculator.factorial(5));
    }

    // 0! and 1! are 1, 20! is the biggest value that fits in long
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "3, 6",
            "5, 120",
            "10, 3628800",
            "12, 479001600",
            "13, 6227020800",
            "20, 2432902008176640000"
    })
    void factorialTypicalAndBoundaryValues(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // factorial of a negative number does not exist
    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-100));
    }

    // 21! does not fit in long so ArithmeticException, 21 is just above the limit
    @Test
    void factorialTooLargeThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(25));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }

    // checking that the right exception type is used for too big and for negative n
    @Test
    void factorialErrorTypesAreNotMixedUp() {
        assertAll(
                () -> assertFalse(isIllegalArgument(() -> calculator.factorial(21)),
                        "21! must throw ArithmeticException, not IllegalArgumentException"),
                () -> assertFalse(isArithmetic(() -> calculator.factorial(-1)),
                        "(-1)! must throw IllegalArgumentException, not ArithmeticException")
        );
    }

    // helpers for the last test
    private static boolean isIllegalArgument(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static boolean isArithmetic(Runnable action) {
        try {
            action.run();
            return false;
        } catch (ArithmeticException e) {
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }
}
