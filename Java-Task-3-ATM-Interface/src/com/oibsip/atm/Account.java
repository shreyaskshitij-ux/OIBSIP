
package com.oibsip.atm;

public class Account 
{
    private String accountId;
    private String userId;
    private int pin;
    private double balance;
    public Account(String accountId, String userId, int pin, double balance) 
   {
        this.accountId = accountId;
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
     }
    public String getAccountId() 
      {
        return accountId;
      }
    public String getUserId() 
      {
        return userId;
   }
    public int getPin() 
       {
        return pin;
     }
    public double getBalance() 
      {
        return balance;
    }
    public void deposit(double amount) 
      {
        if (amount > 0) 
           {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } 
        else 
            {
            System.out.println("Invalid deposit amount.");
        }
    }

    public boolean withdraw(double amount) 
      {
        if (amount > 0 && amount <= balance) 
           {
            balance -= amount;
            System.out.println("Withdrawal successful.");
            return true;
        }
        System.out.println("Insufficient funds or invalid amount.");
        return false;
    }
}
