package demo;

/** Small demo class with a few deliberate code-quality issues for Sonar to find. */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            return 0; // fixed: no unused variable and no empty catch block any more
        }
    }

    /** Security hotspot / vulnerability demo: query built by string concatenation. */
    public String buildUserQuery(String userName) {
        return "SELECT * FROM users WHERE name = '" + userName + "'";
    }

    /** Intentionally left untested to show a coverage gap. */
    public String classify(int n) {
        if (n < 0) {
            if (n < -100) {
                return "very negative";
            }
            return "negative";
        } else if (n == 0) {
            return "zero";
        } else {
            if (n > 100) {
                return "very positive";
            }
            return "positive";
        }
    }
}
