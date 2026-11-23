package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Covers Calculator.classify, which previously had no tests. */
class CalculatorClassifyTest {

    private final Calculator calc = new Calculator();

    @Test
    void classifiesNegativeNumbers() {
        assertEquals("very negative", calc.classify(-500));
        assertEquals("negative", calc.classify(-5));
    }

    @Test
    void classifiesZero() {
        assertEquals("zero", calc.classify(0));
    }

    @Test
    void classifiesPositiveNumbers() {
        assertEquals("positive", calc.classify(5));
        assertEquals("very positive", calc.classify(500));
    }
}
