package bankaccount;

public class BankAccountMain {
    public static void main(String[] args) {
       
        SavingsAccount savings = new SavingsAccount("123456", "Alice Johnson", 1000.0, 5.0);

       
        savings.checkBalance();

    
        savings.deposit(500.0);

        
        savings.withdraw(200.0);

       
        savings.applyInterest();

        
        savings.checkBalance();

        
        System.out.println("Current interest rate: " + savings.getInterestRate() + "%");
    }
}
    

