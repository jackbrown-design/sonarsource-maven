package demo;

/** Deliberately bad, untested code used to check that a failing quality gate blocks the merge. */
public class BadCode {

    public boolean alwaysTrue(int a) {
        // Bug: identical operands on both sides of the comparison.
        if (a == a) {
            return true;
        }
        return false;
    }

    public int swallow(String s) {
        int unused = 42; // Code smell: unused local variable
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            // Code smell: empty catch block
        }
        return 0;
    }
}
