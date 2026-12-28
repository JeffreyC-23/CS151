package starter.deposit.withdraw;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
   A bank account has a balance that can be changed by
   deposits and withdrawals.
*/
public class BankAccount
{
   public static final double MAX_BALANCE = 100000;

   private double balance;
   private Lock balanceChangeLock;
   private Condition sufficientFundsCondition;
   private Condition lessThanMaxBalanceCondition;

   /**
      Constructs a bank account with a zero balance.
   */
   public BankAccount()
   {
      balance = 0;
      balanceChangeLock = new ReentrantLock();
      sufficientFundsCondition = balanceChangeLock.newCondition();               
      lessThanMaxBalanceCondition = balanceChangeLock.newCondition() ;               
   }

   /**
      Deposits money into the bank account.
      @param amount the amount to deposit
   */
   public void deposit(double amount) throws InterruptedException
   {
		// xxx insert your codes
      balanceChangeLock.lock() ;               
      try
      {
		long j = Thread.currentThread().getId() +7;

         while (balance + amount > MAX_BALANCE) {
			// xxx insert your codes
            lessThanMaxBalanceCondition.await();
		 }
         System.out.print("Depositing " + amount/1000 + "K (Thread " + j + ")" );
         double newBalance = balance + amount;
         System.out.println(", new balance is " + newBalance/1000 + "K");
         balance = newBalance;

		// xxx insert your codes
         sufficientFundsCondition.signalAll();
      }
      finally
      {
		// xxx insert your codes
         balanceChangeLock.unlock();               
      }
   }

   /**
      Withdraws money from the bank account.
      @param amount the amount to withdraw
   */
   public void withdraw(double amount)
         throws InterruptedException
   {
	  // xxx insert your codes
      balanceChangeLock.lock();
      try
      {
        long j = Thread.currentThread().getId() +7;
        
         while (balance < amount) {
			// xxx insert your codes
            sufficientFundsCondition.await();
		 }
         System.out.print("Withdrawing " + amount/1000 + "K (Thread " + j + ")" );  
         double newBalance = balance - amount;
         System.out.println(", new balance is " + newBalance/1000 + "K");
         balance = newBalance;

			// xxx insert your codes
         lessThanMaxBalanceCondition.signalAll();
      }
      finally
      {
		// xxx insert your codes
         balanceChangeLock.unlock();
      }
   }

   /**
      Gets the current balance of the bank account.
      @return the current balance
   */
   public double getBalance()
   {
      return balance;
   }
}
