import java.util.*;

class Book {
    String title, author, ISBN;
    static ArrayList<Book> collection = new ArrayList<>();

    Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public static void addBook(Book b) {
        collection.add(b);
    }

    public static void removeBook(Book b) {
        collection.remove(b);
    }

    public static void displayBooks() {
        for (Book b : collection) {
            System.out.println(b.title + " by " + b.author + " (ISBN: " + b.ISBN + ")");
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James", "12345");
        Book b2 = new Book("OOP Concepts", "Alice", "67890");

        addBook(b1);
        addBook(b2);
        displayBooks();

        removeBook(b1);
        System.out.println("\nAfter removing:");
        displayBooks();
    }
}
