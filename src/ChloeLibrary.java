import java.util.ArrayList;
import java.util.Comparator;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;


public class ChloeLibrary {
    private final ArrayList<Book> books;

    public ChloeLibrary() {
        books = new ArrayList<>();
    }

    // Adding a book unless it's null, missing a title or author,
    // or has the same title and author as a book already in the library
    public boolean addBook(Book book) {
        if (book == null
                || book.getTitle() == null || book.getTitle().trim().isEmpty()
                || book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            return false;
        }

        if (findByTitleAndAuthor(book.getTitle(), book.getAuthor()) != null) {
            return false;
        }

        books.add(book);
        return true;
    }

    // Finding book by title
    public Book findByTitle(String title) {
        if (title == null) {
            return null;
        }

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                return book;
            }
        }
        return null;
    }

    // Finding book by author
    public Book findByAuthor(String author) {
        if (author == null) {
            return null;
        }

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author.trim())) {
                return book;
            }
        }
        return null;
    }

    // Finding book by title and author
    private Book findByTitleAndAuthor(String title, String author) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())
                    && book.getAuthor().equalsIgnoreCase(author.trim())) {
                return book;
            }
        }
        return null;
    }

    // Returns a copy so callers can't add or remove books directly
    public ArrayList<Book> getBooksSnapshot() {
        return new ArrayList<>(books);
    }

    // Counting the amount of books in the database
    public int getBookCount() {
        return books.size();
    }

    // Listing all the books in the database
    public String listAll() {
        if (books.isEmpty()) {
            return "No books in the library.";
        }

        StringBuilder result = new StringBuilder();

        for (Book book : books) {
            result.append(book.displayLine()).append("\n");
        }

        return result.toString();
    }

    // Lists titles alphabetically
    public String listBooksByTitle() {
        // Making a copy so the original
        ArrayList<Book> sortedBooks = getBooksSnapshot();

        // Sorting the list by title
        sortedBooks.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));

        StringBuilder result = new StringBuilder();
        char currentLetter = 0;

        // Adding the title under its letter
        for (Book book : sortedBooks) {
            String title = book.getTitle().trim();
            // Skip a title if it's empty
            if (title.isEmpty()) {
                continue;
            }

            // Getting the first letter as an uppercase (for heading)
            char firstLetter = Character.toUpperCase(title.charAt(0));

            // Adding a new heading when the first letter changes
            if (firstLetter != currentLetter) {
                currentLetter = firstLetter;
                result.append(currentLetter).append("\n");
            }

            // Indenting the title under the letter (including the author)
            result.append("  ")
                    .append(title)
                    .append(" — ")
                    .append(book.getAuthor())
                    .append("\n");
        }

        // Returning a message if theres nothing to display
        if (result.length() == 0) {
            return "No books in the library.";
        }

        return result.toString();
    }

    public void saveToFile(Path file) throws IOException {
        try (BufferedWriter writer =
                     Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (Book book : books) {
                writer.write(encode(book.getTitle()));
                writer.write("\t");
                writer.write(encode(book.getAuthor()));
                writer.write("\t");
                writer.write(encode(book.getOriginStory()));
                writer.write("\t");
                writer.write(book.getDateAdded() == null
                        ? "" : book.getDateAdded().toString());
                writer.write("\t");
                writer.write(Integer.toString(book.getRating()));
                writer.write("\t");
                writer.write(Integer.toString(book.getReadCount()));
                writer.write("\t");
                writer.write(encode(book.getCoverImage()));
                writer.newLine();
            }
        }
    }

    public void loadFromFile(Path file) throws IOException {
        if (!Files.exists(file)) {
            return; // First run: no saved file yet.
        }

        ArrayList<Book> loadedBooks = new ArrayList<>();

        try (BufferedReader reader =
                     Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] fields = line.split("\t", -1);
                if (fields.length != 7) {
                    throw new IOException("Invalid book data in file.");
                }

                try {
                    String title = decode(fields[0]);
                    String author = decode(fields[1]);
                    String originStory = decode(fields[2]);
                    LocalDate dateAdded = fields[3].isEmpty()
                            ? null : LocalDate.parse(fields[3]);
                    int rating = Integer.parseInt(fields[4]);
                    int readCount = Integer.parseInt(fields[5]);
                    String coverImage = decode(fields[6]);

                    loadedBooks.add(new Book(title, author, originStory,
                            dateAdded, rating, readCount, decode(fields[6])));
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Invalid book data in file.", ex);
                }
            }
        }

        // Replace the collection only after the whole file loads successfully.
        books.clear();
        books.addAll(loadedBooks);
    }

    private static String encode(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private static String decode(String value) {
        StringBuilder result = new StringBuilder();
        boolean escaped = false;

        for (char ch : value.toCharArray()) {
            if (escaped) {
                switch (ch) {
                    case 't' -> result.append('\t');
                    case 'n' -> result.append('\n');
                    case 'r' -> result.append('\r');
                    case '\\' -> result.append('\\');
                    default -> result.append(ch);
                }
                escaped = false;
            } else if (ch == '\\') {
                escaped = true;
            } else {
                result.append(ch);
            }
        }

        if (escaped) {
            result.append('\\');
        }

        return result.toString();
    }

}
