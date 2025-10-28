import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getISBN() { return isbn; }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " (ISBN: " + isbn + ")";
    }
}

class BookCollection {
    private ArrayList<Book> books = new ArrayList<>();

    // Method to add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book);
    }

    // Method to remove a book by ISBN
    public void removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getISBN().equals(isbn)) {
                System.out.println("Removed: " + books.get(i));
                books.remove(i);
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    // Method to display all books
    public void displayBooks() {
        System.out.println("Books in collection:");
        for (Book book : books) {
            System.out.println("  - " + book);
        }
        if (books.isEmpty()) {
            System.out.println("  (No books in collection)");
        }
    }
}

public class BookDemo {
    public static void main(String[] args) {
        BookCollection collection = new BookCollection();

        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928227");
        Book book2 = new Book("1984", "George Orwell", "978-0451524935");

        // Add books
        collection.addBook(book1);
        collection.addBook(book2);

        // Display all books
        collection.displayBooks();

        // Remove a book
        collection.removeBook("978-0451524935");

        // Display all books again
        collection.displayBooks();
    }
}