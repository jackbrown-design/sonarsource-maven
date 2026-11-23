package demo;

import java.util.ArrayList;
import java.util.List;

/** More demo code with deliberate issues so the Sonar analysis has plenty to report. */
public class ReportService {

    public static List<String> CACHE = new ArrayList<>(); // vulnerability: public mutable static field

    private int unusedCounter = 0; // code smell: unused private field

    public String summarize(List<Integer> values) {
        if (values == null) {
            return "";
        }
        int sum = 0;
        for (int i = 0; i < values.size(); i++) {
            sum += values.get(i);
        }
        System.out.println("Sum is " + sum); // code smell: use a logger instead of System.out
        return "Total: " + sum;
    }

    public int parseOrZero(String text) {
        try {
            return Integer.parseInt(text);
        } catch (Exception e) { // code smell: catching generic Exception
            return 0;
        }
    }

    // Intentionally left untested to show a coverage gap, with high cognitive complexity.
    public String grade(int score, boolean extraCredit) {
        if (score >= 90) {
            return extraCredit ? "A+" : "A";
        } else if (score >= 80) {
            if (extraCredit) {
                return "B+";
            }
            return "B";
        } else if (score >= 70) {
            if (extraCredit && score > 75) {
                return "C+";
            }
            return "C";
        }
        return "F";
    }
}
