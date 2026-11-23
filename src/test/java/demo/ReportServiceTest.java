package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReportServiceTest {

    private final ReportService service = new ReportService();

    @Test
    void summarizesValues() {
        assertEquals("Total: 6", service.summarize(List.of(1, 2, 3)));
    }

    @Test
    void parsesNumbers() {
        assertEquals(42, service.parseOrZero("42"));
        assertEquals(0, service.parseOrZero("nope"));
    }
}
