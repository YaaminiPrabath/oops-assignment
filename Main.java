package yaamini;
class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true; // initially available
    }
}

class Library {
    Book[] books;

    Library(Book[] books) {
        this.books = books;
    }

    // Borrow book
    public void borrowBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (book.isAvailable) {
                    book.isAvailable = false;
                    System.out.println(title + " has been borrowed.");
                } else {
                    System.out.println(title + " is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Return book
    public void returnBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (!book.isAvailable) {
                    book.isAvailable = true;
                    System.out.println(title + " has been returned. It is now available.");
                } else {
                    System.out.println(title + " was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Display all books
    public void displayBooks() {
        System.out.println("\nLibrary Books:");
        for (Book book : books) {
            System.out.println(book.title + " by " + book.author +
                    " | Available: " + book.isAvailable);}}}
public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "Herbert Schildt");
        Book b2 = new Book("Data Structures", "Seymour Lipschutz");
        Book b3 = new Book("Python for Data Science", "Wes McKinney");

        Library library = new Library(new Book[]{b1, b2, b3});

        library.displayBooks();
        library.borrowBook("Java Programming");
        library.displayBooks();
        library.returnBook("Java Programming");
        library.displayBooks();
    }
}