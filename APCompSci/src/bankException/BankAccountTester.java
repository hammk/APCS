package bankException;

import java.util.Scanner;

public class BankAccountTester {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BankAccount bk = new BankAccount();
        System.out.println("Please enter your starting balance: ");
        try {
            bk.deposit(sc.nextDouble());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        
        System.out.println("Please deposit some money into your account:");
        try {
            bk.deposit(sc.nextDouble());
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("Please withdraw some money out of your account: ");
        try {
            bk.withdraw(sc.nextDouble());
        } catch (Exception e) {
            System.err.println("Please enter a valid amount.");
            try {
                bk.withdraw(sc.nextDouble());
            } catch (Exception e1) {
                System.err.println(e1.getMessage());
                throw e1;
            } finally {
                sc.close();
            }
        }
        
        sc.close();
    }

}
