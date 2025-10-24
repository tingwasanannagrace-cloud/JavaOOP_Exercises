package bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {
     private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void depositToAccount(String accountNumber, double amount) {
        for (Account acc : accounts) {
            if (acc.accountNumber.equals(accountNumber)) {
                acc.deposit(amount);
            }
        }
    }

    public void withdrawFromAccount(String accountNumber, double amount) {
        for (Account acc : accounts) {
            if (acc.accountNumber.equals(accountNumber)) {
                acc.withdraw(amount);
            }
        }
    }

    public void displayAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
    

