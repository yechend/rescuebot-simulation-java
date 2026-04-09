package exception;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * InvalidDataFormatExceptio to handle any invalid data format in files
 */
public class InvalidDataFormatException extends Exception {

    /**
     * Constructs a new exception.InvalidDataFormatException with no detail message
     */
    public InvalidDataFormatException() {
        super();
    }

    /**
     * Constructs a new exception.InvalidDataFormatException with the specified warning message
     * @param message : warning message
     */
    public InvalidDataFormatException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception.InvalidDataFormatException with the specified warning message and cause
     * @param message : warning message
     * @param cause : saved for retrieval to review by implementing getCause() method
     */
    public InvalidDataFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}
