package book;

public class Book {
    String title;
    String author;
    String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ")";
    }

    public char getTitle() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getTitle'");
    }
}

