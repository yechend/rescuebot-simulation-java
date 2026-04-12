package exception;

/**
 * @author : Yechen Deng
 * exception.InvalidInputException to handle any invalid inputs
 */
public class InvalidInputException extends Exception {

    /**
     * Constructs a new exception.InvalidCharacteristicException with no detail message
     */
    public InvalidInputException() {
        super();
    }

    /**
     * Constructs a new exception.InvalidCharacteristicException with the specified warning message
     * @param message : warning message
     */
    public InvalidInputException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception.InvalidCharacteristicException with the specified warning message and cause
     * @param message : warning message
     * @param cause : saved for retrieval to review by implementing getCause() method
     */
    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
