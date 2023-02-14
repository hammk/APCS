package bankException;

/**
   A bank account has a balance that can be changed by 
   deposits and withdrawals.
   Modifications by author.
   @author humzahkha0143
*/
public class BankAccount
{  
   /**
      Constructs a bank account with a zero balance
   */
   public BankAccount()
   {   
      balance = 0;
   }

   /**
      Constructs a bank account with a given balance
      @param initialBalance the initial balance
   */
   public BankAccount(double initialBalance) throws NegativeInitialStateException
   {  
       if(initialBalance < 0) throw new NegativeInitialStateException("Balance is below 0!");
       balance = initialBalance;
   }

   /**
      Deposits money into the bank account.
      @param amount the amount to deposit
   */
   public void deposit(double amount) throws NegativeAmountException
   {  
       if(amount > balance) throw new NegativeAmountException("You can't just DEPOSIT a NEGATIVE amount of money, bro!");
       double newBalance = balance + amount;
       balance = newBalance;
   }

   /**
      Withdraws money from the bank account.
      @param amount the amount to withdraw
   */
   public void withdraw(double amount) throws InvalidAmountException
   {   
       if(amount > balance) throw new InvalidAmountException("Can't take more than you have! Please take out a loan instead.");
       double newBalance = balance - amount;
       balance = newBalance;
   }

   /**
      Gets the current balance of the bank account.
      @return the current balance
   */
   public double getBalance()
   {   
      return balance;
   }

   private double balance;
}