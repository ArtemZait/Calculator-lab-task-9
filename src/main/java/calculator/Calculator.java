package calculator;

/**
 * A simple calculator.
 * <p>
 * This JavaDoc is the specification: write your tests against it, not against your code.
 * <p>
 * <b>Error handling (applies to all methods):</b>
 * <ul>
 *     <li>If the result does not exist for the given arguments (the operation is mathematically undefined
 *         or the result is not a real number), the method throws {@link IllegalArgumentException}.</li>
 *     <li>If the result exists but does not fit in the return type of the method,
 *         the method throws {@link ArithmeticException}.</li>
 * </ul>
 * <p>
 * General rules:
 * <ul>
 *     <li>Do NOT change the package, the class name or the method signatures.
 *         The instructor's reference tests depend on them.</li>
 *     <li>All arguments are finite numbers (never NaN or Infinity). The {@code double} arguments are small
 *         enough that results of type {@code double} never overflow.</li>
 *     <li>Results of type {@code double} are compared with a tolerance (delta) of 1e-9.</li>
 *     <li>You may use {@link java.lang.Math}, as long as the results match the specification.</li>
 * </ul>
 */
public class Calculator {

    /**
     * Returns the sum of a and b.
     * <p>
     * Example: {@code add(2, 3) = 5}
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Returns the difference: a minus b.
     * <p>
     * Example: {@code subtract(5, 3) = 2}
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Returns the product of a and b.
     * <p>
     * Example: {@code multiply(3, 4) = 12}
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Returns the quotient: a divided by b.
     * <p>
     * Example: {@code divide(7, 2) = 3.5}
     */
    public double divide(double a, double b) {
        // no result for division by zero
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }

    /**
     * Returns base raised to the integer power exponent.
     * <p>
     * Example: {@code power(2, 3) = 8}
     */
    public double power(double base, int exponent) {
        // 0 to a negative power would be 1 / 0
        if (base == 0 && exponent < 0) {
            throw new IllegalArgumentException("Zero cannot be raised to a negative power");
        }
        double result = Math.pow(base, exponent);
        // result is too big for double
        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Result does not fit in double");
        }
        return result;
    }

    /**
     * Returns the square root of x.
     * <p>
     * Example: {@code sqrt(16) = 4}
     */
    public double sqrt(double x) {
        // root of a negative number is not real
        if (x < 0) {
            throw new IllegalArgumentException("Square root of a negative number");
        }
        return Math.sqrt(x);
    }

    /**
     * Returns the factorial n! = 1 * 2 * ... * n.
     * <p>
     * Example: {@code factorial(5) = 120}
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial of a negative number");
        }
        // 20! is the biggest factorial that fits in long
        if (n > 20) {
            throw new ArithmeticException("Result does not fit in long");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
