package pet;

public class Pet {
    private String name;
    private String species;
    private int age;

    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    // Getters
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public void setName(String name) { this.name = name; }
    public void setSpecies(String species) { this.species = species; }
    public void setAge(int age) { this.age = age; }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
    }

    public double calculateHumanYears() {
        return age * 7.0; // Default conversion
    }
}
    class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    public String getFavoriteToy() { return favoriteToy; }
    public void setFavoriteToy(String favoriteToy) { this.favoriteToy = favoriteToy; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
    }
     @Override
    public double calculateHumanYears() {
        return getAge() * 7.0; // Dogs age roughly 7x faster
    }
}
    class Bird extends Pet {
    private double wingspan; // in centimeters

    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    public double getWingspan() { return wingspan; }
    public void setWingspan(double wingspan) { this.wingspan = wingspan; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
    }
    @Override
    public double calculateHumanYears() {
        return getAge() * 5.0; // Birds age roughly 5x faster
    }
}








