// importing
import java.util.ArrayList;

public class ChloeLibrary {
    private ArrayList<Book> books;

    // Constructor
    public ChloeLibrary(){
        books = new ArrayList<Book>();
    }

    // Method to add book
    public void addbook(Book book) {
        books.add(book);
        System.out.println("Book added to library!;)");
    }
    public boolean addbook(String title, String author) {
        if (title == null || author == null ||
                title.trim().isEmpty() || author.trim().isEmpty()) {
            return false;
        }
        String cleanId = title.trim();
        if (findByTitle(cleanTitle) != null && findByAuthor(cleanAuthor)) {
            return false;
        }
        books.add(new Book(clean, author.trim()));
        return true;
    }

    // Method to display all books in library
    public void displayBooks() {
        for (Book book : books) {
            book.displayBook();
            System.out.println("----------------");
        }
    }

    // Method to search for a book by title
    public void searchBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                book.displayBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Method to search for a book by author
    public void searchBook(String author) {
        for (Book book : books) {
            if (book.author.equalsIgnoreCase(author)) {
                book.displayBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Method to show number of books
    public int getBookCount() {
        return books.size();
    }

    // Method to list books alphabetically by title
    public void listBooksByTitle() {
        ArrayList<Book> sortedBooks = new ArrayList<>(books);


    }
}
