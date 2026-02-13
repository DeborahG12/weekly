

/**
 * Custom exception to check for Bonus points.
 * Thrown when an invalid task is attempted to be added (e.g., null or empty).
 */
public class InvalidTaskException extends Exception {
    public InvalidTaskException(String message) {
        super(message);
    }
}
