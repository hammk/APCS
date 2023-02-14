package bankException;

/**
 * Represents an exception for use with BankAccount; when constructed with a negative balance.
 * @author humzahkha0143
 */

public class NegativeInitialStateException extends RuntimeException {

    public NegativeInitialStateException() {}

    public NegativeInitialStateException(String arg0) {super(arg0);}

}
