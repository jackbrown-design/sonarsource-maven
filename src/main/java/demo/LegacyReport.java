package demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Set;

public class LegacyReport {

    private static final Set<String> ALLOWED_TABLES = Set.of("reports");

    public PreparedStatement buildQuery(Connection conn, String table, String filter) throws SQLException {
        if (table == null || !ALLOWED_TABLES.contains(table)) {
            throw new IllegalArgumentException("Unknown table: " + table);
        }
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + table + " WHERE name = ?");
        ps.setString(1, filter);
        return ps;
    }

    public int total(List<Integer> values) {
        int sum = 0;
        for (Integer value : values) {
            if (value != null) {
                sum += value;
            }
        }
        return sum;
    }

    public String label(int n) {
        if (n < -100) {
            return "very very negative";
        }
        if (n < -10) {
            return "very negative";
        }
        if (n < 0) {
            return "negative";
        }
        if (n == 0) {
            return "zero";
        }
        if (n > 100) {
            return "very very positive";
        }
        if (n > 10) {
            return "very positive";
        }
        return "positive";
    }
}
