// Creating main class

// Importing
import java.util.ArrayList;
import javax.swing.SwingUtilities;
import java.time.LocalDate;

public class Main {
    ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create ONE register to store the repair jobs in memory. Do not create a new register every time a button is pressed.
            ChloeLibrary library = new ChloeLibrary();
            ChloeLibraryFrame frame = new ChloeLibraryFrame(book);
            frame.setVisible(true);


        });
    }
}
