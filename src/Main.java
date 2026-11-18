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
            // Hand the SAME register to the GUI, so buttons can work with its data.
            //RepairTrackerFrame frame = new RepairTrackerFrame(register);
            // A new JFrame starts hidden; make it appear on the desktop.
            //frame.setVisible(true);

        });
    }
}
