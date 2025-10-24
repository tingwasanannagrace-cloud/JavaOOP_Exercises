package electronicsproduct;

public class ElectronicsTest {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine("WM2025", "LG", 28999.00, 24);
        wm.displayProductDetails();

        System.out.println("\nApplying 10% discount...");
        wm.applyDiscount(10);
        System.out.println("Final Price: ₱" + wm.getFinalPrice());

        System.out.println("\nExtending warranty by 12 months...");
        wm.extendWarranty(12);
        wm.displayProductDetails();
    }
}


    

