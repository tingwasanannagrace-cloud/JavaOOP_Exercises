package inventory;

public class InventoryMain {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addProduct("Laptop");
        inv.addProduct("Phone");
        inv.checkLowInventory();
        inv.addProduct("Tablet");
        inv.checkLowInventory();
    }
}

    
    

