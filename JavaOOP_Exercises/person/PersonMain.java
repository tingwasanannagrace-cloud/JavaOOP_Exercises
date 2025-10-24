 package person;

public class PersonMain {
    public static void main(String[] args) {
        Person person1 = new Person("Anna", 19);
        Person person2 = new Person("Grace",21);

        System.out.println(person1.getName() + "\t\t" + person1.getAge());
        System.out.println(person2.getName() + "\t\t" + person2.getAge());


        
    }



    
}