package vehicle;

public class VehicleMain {
     public static void main(String[] args) {
        
        Car car = new Car("Toyota", "Camry", 2023, 15.1);

        
        Truck truck = new Truck("Ford", "F-150", 2022, 3.5);

        car.displayDetails();
        System.out.println();
        truck.displayDetails();

        car.setTrunkSize(16.0);
        truck.setPayloadCapacity(4.0);

        System.out.println("\n Updated Vehicle Details:");
        car.displayDetails();
        System.out.println();
        truck.displayDetails();
    }
}
    

