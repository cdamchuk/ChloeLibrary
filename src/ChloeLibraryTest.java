import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ChloeLibraryTest {

    @TempDir
    Path tempDir;

    private Book book(String title, String author) {
        return new Book(title, author, "", LocalDate.now(), 0, 0, "");
    }

    @Test
    void addsBookAndFindsItByTitle() {
        ChloeLibrary library = new ChloeLibrary();
        Book book = book("The Hobbit", "J.R.R. Tolkien");

        assertTrue(library.addBook(book));
        assertEquals(book, library.findByTitle("The Hobbit"));
        assertEquals(1, library.getBookCount());
    }

    @Test
    void rejectsDuplicateTitleAndAuthor() {
        ChloeLibrary library = new ChloeLibrary();

        assertTrue(library.addBook(book("The Hobbit", "J.R.R. Tolkien")));
        assertFalse(library.addBook(book("The Hobbit", "J.R.R. Tolkien")));
        assertEquals(1, library.getBookCount());
    }

    @Test
    void allowsSameTitleWithDifferentAuthor() {
        ChloeLibrary library = new ChloeLibrary();

        assertTrue(library.addBook(book("The Hobbit", "J.R.R. Tolkien")));
        assertTrue(library.addBook(book("The Hobbit", "Another Author")));
        assertEquals(2, library.getBookCount());
    }

    @Test
    void rejectsBookWithBlankTitle() {
        ChloeLibrary library = new ChloeLibrary();

        assertFalse(library.addBook(book("  ", "J.R.R. Tolkien")));
        assertEquals(0, library.getBookCount());
    }

    @Test
    void titleSearchIgnoresCaseAndSurroundingSpaces() {
        ChloeLibrary library = new ChloeLibrary();
        Book book = book("The Hobbit", "J.R.R. Tolkien");
        library.addBook(book);

        assertEquals(book, library.findByTitle("  the hobbit  "));
    }

    @Test
    void missingTitleReturnsNull() {
        ChloeLibrary library = new ChloeLibrary();

        assertNull(library.findByTitle("Unknown Book"));
    }

    @Test
    void listsBooksAlphabetically() {
        ChloeLibrary library = new ChloeLibrary();
        library.addBook(book("The Hobbit", "J.R.R. Tolkien"));
        library.addBook(book("Animal Farm", "George Orwell"));

        String result = library.listBooksByTitle();

        assertTrue(result.indexOf("Animal Farm") < result.indexOf("The Hobbit"));
    }

    @Test
    void savesAndLoadsBooks() throws IOException {
        ChloeLibrary original = new ChloeLibrary();
        original.addBook(book("The Hobbit", "J.R.R. Tolkien"));
        Path file = tempDir.resolve("books.txt");

        original.saveToFile(file);

        ChloeLibrary loaded = new ChloeLibrary();
        loaded.loadFromFile(file);

        assertEquals(1, loaded.getBookCount());
        assertEquals("J.R.R. Tolkien", loaded.findByTitle("The Hobbit").getAuthor());
    }
}

