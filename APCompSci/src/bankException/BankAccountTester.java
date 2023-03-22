package bankException;

import java.util.Scanner;

/**
 * 
 * @author humzahkha0143
 *
 */

public class BankAccountTester {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BankAccount acct = new BankAccount();
        System.out.println("Please enter your starting balance: ");
        try {
            BankAccount acctbk = new BankAccount(sc.nextDouble());
            acct = acctbk;
        } catch (NegativeInitialStateException e) {
            System.err.println(e.getMessage());
            sc.close();
            throw e;
        }
        
        System.out.println(acct.getBalance() + "\nPlease deposit some money into your account:");
        try {
            acct.deposit(sc.nextDouble());
        } catch (NegativeAmountException e) {
            System.err.println(e.getMessage());
            sc.close();
            throw e;
        }
        
        System.out.println(acct.getBalance() + "\nPlease withdraw some money out of your account: ");
        try {
            acct.withdraw(sc.nextDouble());
        } catch (InvalidAmountException e) {
            System.err.println("Please enter a valid amount.");
            try {
                acct.withdraw(sc.nextDouble());
            } catch (InvalidAmountException e1) {
                System.err.println(e1.getMessage());
                sc.close();
                throw e1;
            } 
        }
        
        System.out.println(acct.getBalance() + "\nSanity check complete.");
        
        sc.close();
    }

}
