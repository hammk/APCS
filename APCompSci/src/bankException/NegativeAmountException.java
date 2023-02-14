package bankException;

/**
 * Represents an exception for use with BankAccount; when a negative amount of money is deposited into an account.
 * @author humzahkha0143
 */

public class NegativeAmountException extends RuntimeException {

    public NegativeAmountException() {}

    public NegativeAmountException(String arg0) {super(arg0);}
    
}
