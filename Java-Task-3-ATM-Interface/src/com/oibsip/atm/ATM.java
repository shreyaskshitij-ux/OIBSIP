
package com.oibsip.atm;

import java.util.List;
import java.util.Scanner;

public class ATM 
{
    private Bank bank;
    private Scanner scanner;

    public ATM() 
       {
        bank = new Bank();
        scanner = new Scanner(System.in);
    }
    public void start() 
    
    {
        System.out.println("********************************");
        System.out.println("     WELCOME TO OIBSIP ATM      ");
        System.out.println("********************************");

        Account account = login();

        if (account == null) 
           {
            System.out.println("Too many incorrect attempts.");
            System.out.println("Access denied!");
            return;
        }

        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + account.getUserId());
        showMenu(account);
    }
    private Account login() 
    {
        int attempts = 3;

        while (attempts > 0) 
        {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            String pinInput = scanner.nextLine();

            try
            {
                int pin = Integer.parseInt(pinInput);
                Account account = bank.authenticate(userId, pin);
                if (account != null) 
                   {
                    return account;
                }

            } 
            catch (NumberFormatException e)
               {
                System.out.println("PIN must be numeric.");
            }

            attempts--;
            System.out.println("Invalid credentials!");
            System.out.println("Attempts remaining: " + attempts);
        }
        return null;
    }

    private void showMenu(Account account)
    {
        int choice;

        do 
           {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.println("==============================");
            choice = readInt("Enter your choice: ");
            switch (choice) 
            {
                case 1:
                    showTransactionHistory(account);
                    break;

                case 2:
                    withdrawMoney(account);
                    break;

                case 3:
                    depositMoney(account);
                    break;

                case 4:
                    transferMoney(account);
                    break;

                case 5:
                    checkBalance(account);
                    break;

                case 6:
                    System.out.println("Thank you for using OIBSIP ATM!");
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } 
        while (choice != 6);
    }

    private void showTransactionHistory(Account account) 
    {
        List<Transaction> history = bank.getTransactionHistory(account.getAccountId());

        System.out.println("\n++++++++ TRANSACTION HISTORY +++++++++");

        if (history.isEmpty())
          {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : history) 
           {
            System.out.println(transaction);
        }
    }

    private void withdrawMoney(Account account) 
    {
        System.out.print("Enter withdrawal amount: Rs. ");
        double amount = readDouble();

     if (bank.withdraw(account, amount)) 
           {
            System.out.println("Withdrawal completed successfully.");
        } 
          else 
            {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    private void depositMoney(Account account) 
       {
        System.out.print("Enter deposit amount: Rs. ");
        double amount = readDouble();

        if (bank.deposit(account, amount)) 
          {
            System.out.println("Deposit completed successfully.");
        } 
        else 
           {
            System.out.println("Invalid deposit amount.");
        }
    }

    private void transferMoney(Account account)
       {
        System.out.print("Enter receiver Account ID: ");
        String receiverId = scanner.nextLine();
        System.out.print("Enter transfer amount: Rs. ");
        double amount = readDouble();

        if (bank.transfer(account, receiverId, amount)) 
            {
            System.out.println("Transfer completed successfully.");
        } 
           else 
             {
            System.out.println("Transfer failed. Check account and balance.");
        }
    }

    private void checkBalance(Account account)
        {

        System.out.println("Available Balance: Rs. " + account.getBalance());
    }
    private int readInt(String message) 
       {
        while (true) 
           {
            System.out.print(message);

            try 
              {
                return Integer.parseInt(scanner.nextLine());
            }
            catch (NumberFormatException e) 
               {
                System.out.println("Please enter a valid number.");
            }
        }
    }

  private double readDouble() 
    {
        while (true) 
       {
            try 
               {
                return Double.parseDouble(scanner.nextLine());
            } 
          catch (NumberFormatException e)
               {
                System.out.print("Invalid amount. Enter again: Rs. ");
            }
        }
    }
}
