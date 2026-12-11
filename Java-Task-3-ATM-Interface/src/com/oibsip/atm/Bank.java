
package com.oibsip.atm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank 
{
    private ArrayList<Account> accounts = new ArrayList<>();
    private Map<String, ArrayList<Transaction>> transactionHistory = new HashMap<>();

    public Bank() 
    {
        accounts.add(new Account("1001", "user1", 1234, 10000));
        accounts.add(new Account("1002", "user2", 5678, 15000));
        for (Account account : accounts) 
        {
            transactionHistory.put(account.getAccountId(), new ArrayList<>());
      }
   }
 public Account authenticate(String userId, int pin)
   {
        for (Account account : accounts) 
      {
            if (account.getUserId().equals(userId)
                    && account.getPin() == pin) 
              {
                return account;
            }
         }
        return null;
    }

    public Account findAccount(String accountId) 
    {
        for (Account account : accounts) 
        {
            if (account.getAccountId().equals(accountId)) 
              {
                return account;
            }
        }
        return null;
    }

    public boolean deposit(Account account, double amount)
     {
        if (amount <= 0) 
           {
            return false;
        }

        account.deposit(amount);
        transactionHistory.get(account.getAccountId()).add(new Transaction("DEPOSIT", amount, "Money deposited"));
        return true;
    }
    public boolean withdraw(Account account, double amount)
   {
        if (amount <= 0 || amount > account.getBalance()) 
           {
            return false;
         }
        account.withdraw(amount);
        transactionHistory.get(account.getAccountId()).add( new Transaction("WITHDRAW", amount, "Money withdrawn") );
        return true;
    }

 public boolean transfer(Account sender, String receiverId, double amount) 
    {
        Account receiver = findAccount(receiverId);

        if (receiver == null || sender == receiver || amount <= 0 || amount > sender.getBalance())
          {
            return false;
        }
        sender.withdraw(amount);
        receiver.deposit(amount);
        transactionHistory.get(sender.getAccountId()).add( new Transaction("TRANSFER", amount, "Transferred to " + receiverId));
        transactionHistory.get(receiver.getAccountId()).add( new Transaction("RECEIVED", amount,"Received from " + sender.getAccountId()));
        return true;
    }
public List<Transaction> getTransactionHistory(String accountId) 
  {
        return transactionHistory.getOrDefault(accountId, new ArrayList<>());
    }
}
