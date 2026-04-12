package exception;

/**
 * @author : Yechen Deng
 * exception.InvalidCharacteristicException to handle any invalid characteristic inputs
 */
public class InvalidCharacteristicException extends Exception{

    /**
     * Constructs a new exception.InvalidCharacteristicException with no detail message
     */
    public InvalidCharacteristicException() {
        super();
    }

    /**
     * Constructs a new exception.InvalidCharacteristicException with the specified warning message
     * @param message : warning message
     */
    public InvalidCharacteristicException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception.InvalidCharacteristicException with the specified warning message and cause
     * @param message : warning message
     * @param cause : saved for retrieval to review by implementing getCause() method
     */
    public InvalidCharacteristicException(String message, Throwable cause) {
        super(message, cause);
    }
}

