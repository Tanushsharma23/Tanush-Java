import java.util.ArrayList;
import java.util.Iterator;

class Book {
    private String isbn;
    private String title;
    private String author;
    private double price;

    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return String.format("ISBN: %s | Title: %s | Author: %s | Price: %.2f", isbn, title, author, price);
    }
}

public class LibrarySystem {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book newBook) {
        for (Book b : books) {
            if (b.getIsbn().equalsIgnoreCase(newBook.getIsbn())) {
                System.out.println("Duplicate ISBN rejected: " + newBook.getIsbn());
                return;
            }
        }
        books.add(newBook);
    }

    public Book searchByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equalsIgnoreCase(isbn)) return b;
        }
        return null;
    }

    public void removeBook(String isbn) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            if (it.next().getIsbn().equalsIgnoreCase(isbn)) {
                it.remove();
                System.out.println("Removed ISBN: " + isbn);
                return;
            }
        }
        System.out.println("ISBN not found: " + isbn);
    }

    public void displayAllBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        LibrarySystem lib = new LibrarySystem();
        lib.addBook(new Book("B101", "Clean Code", "Robert Martin", 550));
        lib.addBook(new Book("B102", "Effective Java", "Joshua Bloch", 650));
        lib.addBook(new Book("B101", "Duplicate Book", "Author", 300));

        System.out.println("Search B102: " + lib.searchByIsbn("B102"));
        lib.removeBook("B101");
        System.out.println("Remaining books:");
        lib.displayAllBooks();
    }
}