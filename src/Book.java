// Creating Book Class

// importing arraylist
import java.time.LocalDate;
import java.util.ArrayList;

public class Book {
    // Adding private attributes
    private String title;
    private String author;
    private String originStory;
    private LocalDate dateAdded;
    private int rating;
    private int readCount;
    private String coverImage;

    // Adding arraylist
    private ArrayList<ChloeLibrary> library;


    // Adding constructor
    public Book(String title, String author) {
        this(title, author, "", LocalDate.now(), 0, 0, "");
    }

    public Book(String title, String author, String originStory, LocalDate dateAdded, int rating, int readCount, String coverImage) {
        this.title = title;
        this.author = author;
        this.originStory = originStory;
        this.dateAdded = dateAdded;
        this.rating = rating;
        this.readCount = readCount;
        this.coverImage = coverImage;

        library = new ArrayList<>();
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getOriginStory() {
        return originStory;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    public int getRating() {
        return rating;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public int getReadCount() {
        return readCount;
    }

    // Setters
    public void setRating(int rating) {
        this.rating = rating;
    }

    public void recordRead() {
        readCount++;
    }

    public String displayLine() {
        return title + " By: " + author + " Rating: " + rating + " Read Count: " + readCount;
    }
}