package org.example;

public class CalculatorRegressionTest {
    public static void main(String[] args) {
        assertEquals(5, expression(10, 2, Operator.DIVIDE).evaluate());
        assertEquals(0, expression(0, 5, Operator.DIVIDE).evaluate());
        assertEquals(12, expression(10, 2, Operator.ADD).evaluate());
        assertArithmeticError(expression(10, 0, Operator.DIVIDE));
        assertArithmeticError(new Expression(expression(10, 0, Operator.DIVIDE),
                new Number(4), Operator.ADD));
        System.out.println("All calculator regression checks passed.");
    }

    private static Expression expression(int left, int right, Operator operator) {
        return new Expression(new Number(left), new Number(right), operator);
    }

    private static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void assertArithmeticError(ArithmeticExpression expression) {
        try {
            expression.evaluate();
            throw new AssertionError("Expected division by zero to fail");
        } catch (ArithmeticException expected) {
            // Expected failure. An invalid expression must not produce a number.
        }
    }
}
