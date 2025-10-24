package customer;

public class CustomerMain {
    public static void main(String[] args) {
       
        Customer c1 = new Customer("Lee Min Hoo", "leeminhoo@gmail.com");
        c1.addPurchase(150.0);
        c1.addPurchase(200.0);
        c1.displayCustomerInfo();

        System.out.println("\n-------------------------\n");

        
        LoyalCustomer c2 = new LoyalCustomer("Lily Aguas", "lilyaguas@gmai.com", 10.0);
        c2.addPurchase(300.0);
        c2.addPurchase(450.0);
        c2.displayCustomerInfo();
    }
}
    

