import javax.swing.*;
import java.awt.*;

// Windows for the GUI
public class ChloeLibraryFrame extends JFrame {
    private final ChloeLibrary library;
    private final JTextField titleField = new JTextField(20);
    private final JTextField authorField = new JTextField(20);
    private final JTextArea outputArea = new JTextArea(15, 40);
    private final JLabel statusLabel = new JLabel("Ready.");

    // Setting up window and building interface
    public ChloeLibraryFrame(ChloeLibrary library) {
        this.library = library;

        setTitle("Chloe's Library");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);

        buildUi();
    }

    // Arranging the layout
    private void buildUi() {
        // Entering title and author
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        formPanel.add(new JLabel("Book title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);

        // Library actions
        JButton addButton = new JButton("Add Book");
        JButton viewButton = new JButton("View All");
        JButton sortButton = new JButton("Sort A-Z");
        JButton searchButton = new JButton("Search Title");

        // Connecting the buttons to the methods
        addButton.addActionListener(e -> handleAdd());
        viewButton.addActionListener(e -> handleView());
        sortButton.addActionListener(e ->
                outputArea.setText(library.listBooksByTitle()));
        searchButton.addActionListener(e -> handleSearch());

        // Putting the buttons in a row
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(searchButton);

        // Displaying the output area
        outputArea.setEditable(false);

        // Putting the buttons above the status message
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.add(buttonPanel, BorderLayout.NORTH);
        footerPanel.add(statusLabel, BorderLayout.SOUTH);

        // Arranging the main parts of the GUI
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(formPanel, BorderLayout.NORTH);
        content.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        content.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(content);
    }

    // Validating the details and asking the library to add the book
    private void handleAdd() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        // Requires both title and author
        if (title.isEmpty() || author.isEmpty()) {
            statusLabel.setText("Enter both a title and an author.");
            return;
        }

        // two argument book constructor
        Book book = new Book(title, author);

        // Library checking if the book can be added
        if (!library.addBook(book)) {
            statusLabel.setText("Could not add book; it may already be in the library.");
            return;
        }

        // Clearing the form and refreshing the books displayed
        statusLabel.setText("Book added.");
        titleField.setText("");
        authorField.setText("");
        handleView();
    }

    // Displaying all the books in the library
    private void handleView() {
        outputArea.setText(library.listAll());
    }

    // finding and displaying a book using the title
    private void handleSearch() {
        String title = titleField.getText().trim();

        // Needing a title to search for
        if (title.isEmpty()) {
            statusLabel.setText("Enter a title to search.");
            return;
        }

        Book match = library.findByTitle(title);

        // Displaying the result of the matching book or declaring it wasn't found
        if (match == null) {
            outputArea.setText("Book not found.");
            statusLabel.setText("Search completed: not found.");
        } else {
            outputArea.setText(match.displayLine());
            statusLabel.setText("Book found.");
        }
    }
}
