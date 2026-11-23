package demo;

/** New demo class with a couple of deliberate issues so the next analysis shows new findings. */
public class TextFormatter {

    public String label(String kind, int count) {
        if (kind.equals("user")) { // code smell: literal compared with equals on the wrong side (NPE risk)
            return "Users: " + count;
        }
        if (kind.equals("admin")) {
            return "Admins: " + count;
        }
        if (kind.equals("guest")) {
            return "Guests: " + count;
        }
        return "Unknown: " + count;
    }

    public String shout(String text) {
        return text.toUpperCase() + "!"; // not null-safe on purpose
    }
}
