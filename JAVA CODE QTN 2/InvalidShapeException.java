/**
 * Custom exception for invalid shape dimensions.
 * This is a checked exception (extends Exception).
 * Made checked to force handling of invalid shape creation at compile time.
 */
public class InvalidShapeException extends Exception {

              public InvalidShapeException(String message) {
                            super(message);
              }
}