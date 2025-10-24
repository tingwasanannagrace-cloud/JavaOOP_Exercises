package pet;

public class PetMain {
     public static void main(String[] args) {
        Dog dog = new Dog("Buddy", 4, "Rubber Bone");
        Bird bird = new Bird("Tweety", 2, 25.5);

        System.out.println("Dog Details:");
        dog.displayDetails();
        System.out.println("Age in Human Years: " + dog.calculateHumanYears());

        System.out.println("\nBird Details:");
        bird.displayDetails();
        System.out.println("Age in Human Years: " + bird.calculateHumanYears());
    }
}


    

