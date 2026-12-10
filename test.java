import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class test {

    Calculator calculator = new Calculator();

    @Test
    void addition() {
        assertEquals("5", calculator.calculate("2 + 3"));
    }

    @Test
    void subtraction() {
        assertEquals("6", calculator.calculate("10 - 4"));
    }

    @Test
    void multiplication() {
        assertEquals("20", calculator.calculate("4 * 5"));
    }

    @Test
    void division() {
        assertEquals("5", calculator.calculate("20 / 4"));
    }

    @Test
    void multiplicationBeforeAddition() {
        assertEquals("14", calculator.calculate("2 + 3 * 4"));
    }

    @Test
    void divisionBeforeAddition() {
        assertEquals("7", calculator.calculate("3 + 8 / 2"));
    }

    @Test
    void multiplicationBeforeSubtraction() {
        assertEquals("14", calculator.calculate("20 - 2 * 3"));
    }

    @Test
    void parenthesesChangeOrder() {
        assertEquals("20", calculator.calculate("(2 + 3) * 4"));
    }

    @Test
    void parenthesesWithSubtraction() {
        assertEquals("12", calculator.calculate("(20 - 8)"));
    }

    @Test
    void nestedParentheses() {
        assertEquals("21", calculator.calculate("((2 + 5) * 3)"));
    }

    @Test
    void decimalAddition() {
        assertEquals("4.5", calculator.calculate("2.25 + 2.25"));
    }

    @Test
    void decimalMultiplication() {
        assertEquals("7.5", calculator.calculate("2.5 * 3"));
    }

    @Test
    void negativeNumber() {
        assertEquals("-5", calculator.calculate("-2 - 3"));
    }

    @Test
    void negativeResult() {
        assertEquals("-10", calculator.calculate("5 - 15"));
    }

    @Test
    void multiplicationByZero() {
        assertEquals("0", calculator.calculate("25 * 0"));
    }

    @Test
    void additionWithZero() {
        assertEquals("8", calculator.calculate("8 + 0"));
    }

    @Test
    void multipleAdditions() {
        assertEquals("10", calculator.calculate("2 + 3 + 5"));
    }

    @Test
    void multipleMultiplications() {
        assertEquals("24", calculator.calculate("2 * 3 * 4"));
    }

    @Test
    void divisionProducesDecimal() {
        assertEquals("2.5", calculator.calculate("5 / 2"));
    }

    @Test
    void complexExpression() {
        assertEquals("17", calculator.calculate("(2 + 3) * 4 - 3"));
    }
    @Test
    void divisionByZero() {
        String result = calculator.calculate("10 / 0");

        assertTrue(result.startsWith("Error:"));
    }

    @Test
    void emptyExpression() {
        String result = calculator.calculate("");

        assertTrue(result.startsWith("Error:"));
    }

    @Test
    void invalidOperator() {
        String result = calculator.calculate("5 $ 3");

        assertTrue(result.startsWith("Error:"));
    }

    @Test
    void missingClosingParenthesis() {
        String result = calculator.calculate("(2 + 3");

        assertTrue(result.startsWith("Error:"));
    }

    @Test
    void consecutiveOperators() {
        String result = calculator.calculate("5 + * 3");

        assertTrue(result.startsWith("Error:"));
    }
}