package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class LegacyReportTest {

    private final LegacyReport report = new LegacyReport();

    @Test
    void buildsParameterizedQueryAndBindsFilter() throws SQLException {
        String[] preparedSql = new String[1];
        String[] boundFilter = new String[1];
        int[] boundIndex = new int[1];
        PreparedStatement statement = (PreparedStatement) Proxy.newProxyInstance(
                PreparedStatement.class.getClassLoader(),
                new Class<?>[] {PreparedStatement.class},
                (proxy, method, args) -> {
                    if ("setString".equals(method.getName())) {
                        boundIndex[0] = (int) args[0];
                        boundFilter[0] = (String) args[1];
                        return null;
                    }
                    throw new UnsupportedOperationException(method.getName());
                });
        Connection connection = (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[] {Connection.class},
                (proxy, method, args) -> {
                    if ("prepareStatement".equals(method.getName())) {
                        preparedSql[0] = (String) args[0];
                        return statement;
                    }
                    throw new UnsupportedOperationException(method.getName());
                });
        String filter = "' OR 1=1 --";

        PreparedStatement result = report.buildQuery(connection, "reports", filter);

        assertSame(statement, result);
        assertEquals("SELECT * FROM reports WHERE name = ?", preparedSql[0]);
        assertEquals(1, boundIndex[0]);
        assertEquals(filter, boundFilter[0]);
    }

    @Test
    void rejectsTablesOutsideAllowlist() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> report.buildQuery(null, "users", "any"));

        assertEquals("Unknown table: users", exception.getMessage());
    }

    @Test
    void totalSkipsNullValues() {
        assertEquals(6, report.total(Arrays.asList(1, null, 2, 3)));
    }

    @Test
    void labelsNumbersAtEachThreshold() {
        assertEquals("very very negative", report.label(-101));
        assertEquals("very negative", report.label(-11));
        assertEquals("negative", report.label(-1));
        assertEquals("zero", report.label(0));
        assertEquals("positive", report.label(1));
        assertEquals("very positive", report.label(11));
        assertEquals("very very positive", report.label(101));
    }
}
