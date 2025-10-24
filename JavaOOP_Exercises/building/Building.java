package building;

public class Building {
    private String address;
    private int numberOfFloors;
    private double totalArea; // in square meters

    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.totalArea = totalArea;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public double getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(double totalArea) {
        this.totalArea = totalArea;
    }

    public void displayBuildingInfo() {
        System.out.println("Building Information:");
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sq.m");
    }
}
    class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double rentPerApartment; // per month

    public ResidentialBuilding(String address, int numberOfFloors, double totalArea, int numberOfApartments, double rentPerApartment) {
        super(address, numberOfFloors, totalArea);
        this.numberOfApartments = numberOfApartments;
        this.rentPerApartment = rentPerApartment;
    }

    public int getNumberOfApartments() {
        return numberOfApartments;
    }

    public void setNumberOfApartments(int numberOfApartments) {
        this.numberOfApartments = numberOfApartments;
    }

    public double getRentPerApartment() {
        return rentPerApartment;
    }
    public void setRentPerApartment(double rentPerApartment) {
        this.rentPerApartment = rentPerApartment;
    }

    public double calculateTotalRent() {
        return numberOfApartments * rentPerApartment;
    }

    @Override
    public void displayBuildingInfo() {
        super.displayBuildingInfo();
        System.out.println("Number of Apartments: " + numberOfApartments);
        System.out.println("Rent per Apartment: $" + rentPerApartment);
        System.out.println("🏠 Total Monthly Rent: $" + calculateTotalRent());
    }
}
    class CommercialBuilding extends Building {
    private double officeSpace; // in square meters
    private double rentPerSquareMeter; // per month

    public CommercialBuilding(String address, int numberOfFloors, double totalArea, double officeSpace, double rentPerSquareMeter) {
        super(address, numberOfFloors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSquareMeter = rentPerSquareMeter;
    }

    public double getOfficeSpace() {
        return officeSpace;
    }

    public void setOfficeSpace(double officeSpace) {
        this.officeSpace = officeSpace;
    }
    public double getRentPerSquareMeter() {
        return rentPerSquareMeter;
    }

    public void setRentPerSquareMeter(double rentPerSquareMeter) {
        this.rentPerSquareMeter = rentPerSquareMeter;
    }

    public double calculateTotalRent() {
        return officeSpace * rentPerSquareMeter;
    }

    @Override
    public void displayBuildingInfo() {
        super.displayBuildingInfo();
        System.out.println("Office Space: " + officeSpace + " sq.m");
        System.out.println("Rent per Square Meter: $" + rentPerSquareMeter);
        System.out.println("Total Monthly Rent: $" + calculateTotalRent());
    }
}
