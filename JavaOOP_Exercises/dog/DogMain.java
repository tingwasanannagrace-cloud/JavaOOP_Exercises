package dog;

public class DogMain {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Golden", "Golden Retriever");
        Dog dog2 = new Dog("Asher", "Bulldog");

        dog1.setName("Golden");
        dog1.setBreed("Golden Retriever");

        dog2.setName("Asher");
        dog2.setBreed("Bulldog");

        System.out.println("Dog 1: " + dog1.getName() + ", Breed: " + dog1.getBreed());
        System.out.println("Dog 2: " + dog2.getName() + ", Breed: " + dog2.getBreed());
    }
}



