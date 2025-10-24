package book;

import java.util.ArrayList;
import java.util.List;

public class BookMain {
    public static void main(String[] args) {
        List<Book> collection = new ArrayList<>();

        Book book1 = new Book("My Husband Is a Mafia Boss", "YanaJin", "123456789");
        Book book2 = new Book("She's Dating the Gangster", "Bianca Bernardino", "987654321");
        Book book3 = new Book("Diary ng Panget", "HaveYouSeenThisGirl", "765392361");

        collection.add(book1);
        collection.add(book2);
        collection.add(book3);

        collection.remove(book1);

        for (Book book : collection) {
            System.out.println(book);
        }
    }
}
    

