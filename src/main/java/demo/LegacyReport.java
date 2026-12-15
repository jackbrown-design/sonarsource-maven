package demo;

import java.util.List;

/** Deliberately poor code to trip the quality gate: smells, a hotspot and no test coverage. */
public class LegacyReport {

    public String buildQuery(String table, String filter) {
        return "SELECT * FROM " + table + " WHERE name = '" + filter + "'";
    }

    public int total(List<Integer> values) {
        int unused = 0;
        int sum = 0;
        for (int i = 0; i < values.size(); i++) {
            try {
                sum += values.get(i);
            } catch (Exception e) {
            }
        }
        return sum;
    }

    public String label(int n) {
        if (n < 0) {
            if (n < -10) {
                if (n < -100) {
                    return "very very negative";
                }
                return "very negative";
            }
            return "negative";
        } else if (n == 0) {
            return "zero";
        } else {
            if (n > 10) {
                if (n > 100) {
                    return "very very positive";
                }
                return "very positive";
            }
            return "positive";
        }
    }
}
