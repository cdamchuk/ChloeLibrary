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

    // Method to display ReadCount
    public void displayReadCount() {
        System.out.println("Read Count: " + readCount);
    }

    // Method to display date added
    public void displayDateAdded() {
        System.out.println("Date Added: " + dateAdded);
    }

    // Method to display origin story
    public void displayOriginStory() {
        System.out.println("Origin Story: " + originStory);
    }

    //Method to display all book details
    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Rating: " + rating);
        System.out.println("Read Count: " + readCount);
        System.out.println("Date Added: " + dateAdded);
        System.out.println("Origin Story: " + originStory);
    }
}