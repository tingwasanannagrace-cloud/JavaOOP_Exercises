package bank;

public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account acc1 = new Account("001", "Monalisa Quiran", 1000);
        Account acc2 = new Account("002", "Erica Mae Mundiz", 1500);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        bank.depositToAccount("001", 500);
        bank.withdrawFromAccount("002", 200);

        bank.displayAccounts();
    }
}
    

