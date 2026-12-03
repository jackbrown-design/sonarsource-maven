package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    void multiplyByZeroReturnsZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    void divideByZeroReturnsZero() {
        assertEquals(0, calc.divide(1, 0));
    }
}
