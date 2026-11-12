// Creating Book Class

// importing arraylist
import java.util.ArrayList;

public class Book {
    // Adding private attributes
    private String bookTitle;
    private String bookAuthor;
    private String originStory;
    private String dateAdded;
    private int rating;
    private int readCount;

    // Adding arraylist
    private ArrayList<ChloeLibrary> library;


    // Adding constructor
    public Book(String bootTitle, String bookAuthor, String originStory, String dateAdded, int rating, int readCount) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.originStory = originStory;
        this.dateAdded = dateAdded;
        this.rating = rating;
        this.readCount = readCount;

        library = new ArrayList<>();
    }

}