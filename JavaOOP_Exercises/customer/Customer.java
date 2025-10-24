package customer;

import java.util.ArrayList;
import java.util.List;

public class Customer {
     private String name;
    private String email;
    private List<Double> purchaseHistory;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Double> getPurchaseHistory() {
        return purchaseHistory;
    }

    public void setPurchaseHistory(List<Double> purchaseHistory) {
        this.purchaseHistory = purchaseHistory;
    }

   
    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.println(" Purchase added: $" + amount);
        } else {
            System.out.println("Purchase amount must be positive!");
        }
    }

    
    public double calculateTotalExpenditure() {
        double total = 0;
        for (double amount : purchaseHistory) {
            total += amount;
        }
        return total;
    }

    public void displayCustomerInfo() {
        System.out.println(" Customer Info:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Expenditure: $" + calculateTotalExpenditure());
    }
}
    class LoyalCustomer extends Customer {
    private double discountRate; // in percentage

   
    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

   
    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public double applyDiscount() {
        double total = calculateTotalExpenditure();
        double discount = total * (discountRate / 100);
        double discountedTotal = total - discount;
        System.out.println(" Discount applied (" + discountRate + "%): -$" + discount);
        return discountedTotal;
    }

    @Override
    public void displayCustomerInfo() {
        super.displayCustomerInfo();
        System.out.println("Loyalty Discount Rate: " + discountRate + "%");
        System.out.println("Total After Discount: $" + applyDiscount());
    }
}
