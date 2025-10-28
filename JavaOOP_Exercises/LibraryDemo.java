import java.util.ArrayList;

class Book {
    private String title;
    private String author;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book);
    }

    // Remove a book by title
    public void removeBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                System.out.println("Removed: " + books.get(i));
                books.remove(i);
                return;
            }
        }
        System.out.println("Book with title \"" + title + "\" not found.");
    }

    // Display all books
    public void displayBooks() {
        System.out.println("Library collection:");
        for (Book book : books) {
            System.out.println("  - " + book);
        }
        if (books.isEmpty()) {
            System.out.println("  (No books in library)");
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("To Kill a Mockingbird", "Harper Lee");
        Book book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald");

        // Add books
        library.addBook(book1);
        library.addBook(book2);

        // Display books
        library.displayBooks();

        // Remove a book
        library.removeBook("The Great Gatsby");

        // Display books again
        library.displayBooks();
    }
}