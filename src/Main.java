// Creating main class

// Importing
import javax.swing.SwingUtilities;
import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create ONE library, load its saved books, and pass it to the GUI.
            Path dataFile = Path.of("books.txt");
            ChloeLibrary library = new ChloeLibrary();

            try {
                library.loadFromFile(dataFile);
            } catch (IOException ex) {
                ex.printStackTrace();
            }

            ChloeLibraryFrame frame = new ChloeLibraryFrame(library);
            frame.setVisible(true);
        });
    }
}

