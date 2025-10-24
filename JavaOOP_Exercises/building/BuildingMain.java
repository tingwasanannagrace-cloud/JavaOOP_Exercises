package building;

public class BuildingMain {
     public static void main(String[] args) {
       
        ResidentialBuilding rb = new ResidentialBuilding(
                "Prk 3 Haguimitan Monkayo", 10, 5000.0, 40, 1200.0
        );

        
        CommercialBuilding cb = new CommercialBuilding(
                "Magsaysay St. Poblacion", 8, 8000.0, 6000.0, 25.0
        );

        
        System.out.println("=== Residential Building Details ===");
        rb.displayBuildingInfo();

        System.out.println("\n----------------------------\n");

        System.out.println("=== Commercial Building Details ===");
        cb.displayBuildingInfo();
    }
}

    

