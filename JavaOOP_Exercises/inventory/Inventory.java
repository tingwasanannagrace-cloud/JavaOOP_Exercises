package inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
     private List<String> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public List<String> getProducts() { return products; }
    public void setProducts(List<String> products) { this.products = products; }


    public void addProduct(String product) {
        products.add(product);
        System.out.println(product + " added to inventory.");
    }

    public void removeProduct(String product) {
        products.remove(product);
        System.out.println(product + " removed from inventory.");
    }

    public void checkLowInventory() {
        if (products.size() < 3)
            System.out.println("Warning: Low inventory!");
        else
            System.out.println("Inventory level is sufficient.");
    }
}
    

