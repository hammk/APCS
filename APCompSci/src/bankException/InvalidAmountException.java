package bankException;

/**
 * Represents an exception for use with BankAccount; when the amount withdrawn is greater than the stored balance.
 * @author humzahkha0143
 */

public class InvalidAmountException extends RuntimeException {

    public InvalidAmountException() {}

    public InvalidAmountException(String arg0) {super(arg0);}

}
