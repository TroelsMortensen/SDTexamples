package guard;

public class Check {
    // Two different entry points for two different intents
    public static final Guard Against = new Guard();
    public static final Requirement That = new Requirement();

    // Inner class for Negative Constraints
    public static class Guard {
        public void nullValue(Object o, String name) {
            if (o == null) throw new IllegalArgumentException(name + " is null");
        }
    }

    // Inner class for Positive Constraints
    public static class Requirement {
        public void isTrue(boolean condition, String message) {
            if (!condition) throw new IllegalStateException("Requirement failed: " + message);
        }

        public void isAdult(int age) {
            if (age < 18) throw new IllegalArgumentException("Must be 18 or older.");
        }
    }
}
