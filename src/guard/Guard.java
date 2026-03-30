package guard;

public class Guard {
    // Private constructor prevents instantiation (Utility Class Pattern)
    private Guard() {}

    /**
     * Guards against null objects.
     */
    public static void againstNull(Object input, String parameterName) {
        if (input == null) {
            throw new IllegalArgumentException(parameterName + " cannot be null.");
        }
    }

    public static void againstNegative(double value, String parameterName) {
        if (value < 0) {
            throw new IllegalArgumentException(parameterName + " cannot be negative.");
        }
    }
}
