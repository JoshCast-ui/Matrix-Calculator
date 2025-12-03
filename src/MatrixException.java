/**
 * An exception that will be thrown by the Matrix class.
 * 
 * This is a checked exception and must be handled.
 * @author Ian Ellefsen
 */
/**
 * 
 */
public class MatrixException extends Exception {
    public MatrixException() {
        super();
    }
    
    /**
     * 
     * @param message
     */
    public MatrixException(String message) {
        super(message);
    }
    
    /**
     * 
     * @param message
     * @param cause
     */
    public MatrixException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * @param cause
     */
    public MatrixException(Throwable cause) {
        super(cause);
    } 
}
