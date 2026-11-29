import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;


// Window for the library GUI
public class ChloeLibraryFrame extends JFrame {
    private final ChloeLibrary library;

    // Input fields for the details stored in a Book
    private final JTextField titleField = new JTextField(22);
    private final JTextField authorField = new JTextField(22);
    private final JTextArea originStoryArea = new JTextArea(3, 22);
    private final JTextField dateAddedField =
            new JTextField(LocalDate.now().toString(), 22);
    private final JTextField ratingField = new JTextField("0", 22);
    private final JTextField readCountField = new JTextField("0", 22);
    private final JTextField coverImageField = new JTextField(18);

    // Components for showing the cover, books and status
    private final JLabel coverPreview =
            new JLabel("No cover selected", SwingConstants.CENTER);
    private final JTextArea outputArea = new JTextArea(12, 45);
    private final JLabel statusLabel = new JLabel("Ready.");

    // Setting up the window and building the interface
    public ChloeLibraryFrame(ChloeLibrary library) {
        this.library = library;

        setTitle("Chloe's Library");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 750);
        setLocationRelativeTo(null);

        buildUi();
    }

    // Arranging the input fields, buttons and output area
    private void buildUi() {
        // Creating the panel for entering book details
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Book details"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        // Adding fields for the book details
        addFormRow(formPanel, c, 0, "Title:", titleField);
        addFormRow(formPanel, c, 1, "Author:", authorField);

        // Allowing a longer origin story to be entered
        originStoryArea.setLineWrap(true);
        originStoryArea.setWrapStyleWord(true);
        JScrollPane storyScroll = new JScrollPane(originStoryArea);
        addFormRow(formPanel, c, 2, "Origin story:", storyScroll);

        addFormRow(formPanel, c, 3, "Date added (YYYY-MM-DD):",
                dateAddedField);
        addFormRow(formPanel, c, 4, "Rating (whole number):", ratingField);
        addFormRow(formPanel, c, 5, "Read count (whole number):",
                readCountField);

        // Adding a button to choose a cover image from the computer
        JButton browseButton = new JButton("Choose image...");
        browseButton.addActionListener(e -> chooseCoverImage());

        JPanel imagePathPanel = new JPanel(new BorderLayout(5, 0));
        imagePathPanel.add(coverImageField, BorderLayout.CENTER);
        imagePathPanel.add(browseButton, BorderLayout.EAST);
        addFormRow(formPanel, c, 6, "Cover image:", imagePathPanel);

        // Displaying a preview of the selected cover image
        coverPreview.setPreferredSize(new Dimension(150, 150));
        coverPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        addFormRow(formPanel, c, 7, "Preview:", coverPreview);

        // Creating buttons for the library actions
        JButton addButton = new JButton("Add Book");
        JButton viewButton = new JButton("View All");
        JButton sortButton = new JButton("Sort A-Z");
        JButton searchButton = new JButton("Search Title");

        // Connecting the buttons to their actions
        addButton.addActionListener(e -> handleAdd());
        viewButton.addActionListener(e -> showAllBooks());
        sortButton.addActionListener(e -> {
            outputArea.setText(library.listBooksByTitle());
            statusLabel.setText("Books sorted by title.");
        });
        searchButton.addActionListener(e -> handleSearch());

        // Putting the buttons in a row
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(searchButton);

        // Making the output area read-only
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        // Putting the buttons, output and status message together
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // Arranging the main parts of the window
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(formPanel, BorderLayout.NORTH);
        content.add(bottomPanel, BorderLayout.CENTER);

        setContentPane(content);
    }

    // Adding a label and input component to one row of the form
    private void addFormRow(JPanel panel, GridBagConstraints c,
                            int row, String label, Component input) {
        c.gridy = row;

        c.gridx = 0;
        c.weightx = 0;
        panel.add(new JLabel(label), c);

        c.gridx = 1;
        c.weightx = 1;
        panel.add(input, c);
    }

    // Letting the user choose a cover image and showing its preview
    private void chooseCoverImage() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            coverImageField.setText(path);
            updateCoverPreview(path);
        }
    }

    // Loading and resizing the cover image for the preview
    private void updateCoverPreview(String path) {
        if (path == null || path.isBlank()) {
            coverPreview.setIcon(null);
            coverPreview.setText("No cover selected");
            return;
        }

        ImageIcon original = new ImageIcon(path);

        // Showing a message if the image could not be loaded
        if (original.getIconWidth() <= 0) {
            coverPreview.setIcon(null);
            coverPreview.setText("Image couldn't be loaded");
            return;
        }

        Image scaled = original.getImage().getScaledInstance(
                140, 140, Image.SCALE_SMOOTH);

        coverPreview.setText("");
        coverPreview.setIcon(new ImageIcon(scaled));
    }

    // Checking the input, creating the book and saving it
    private void handleAdd() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        // Requiring both a title and an author
        if (title.isEmpty() || author.isEmpty()) {
            statusLabel.setText("Enter both a title and an author.");
            return;
        }

        try {
            String story = originStoryArea.getText().trim();
            LocalDate dateAdded =
                    LocalDate.parse(dateAddedField.getText().trim());
            int rating = Integer.parseInt(ratingField.getText().trim());
            int readCount = Integer.parseInt(readCountField.getText().trim());
            String coverImage = coverImageField.getText().trim();

            // Creating a book with all seven Book fields
            Book book = new Book(title, author, story, dateAdded,
                    rating, readCount, coverImage);

            // Asking the library to add the book
            if (!library.addBook(book)) {
                statusLabel.setText(
                        "Could not add book; that title and author may already exist.");
                return;
            }

            // Saving the library to a text file
            library.saveToFile(Path.of("books.txt"));
            statusLabel.setText("Book added and saved.");

            // Clearing the form and refreshing the displayed books
            clearForm();
            showAllBooks();

        } catch (java.time.format.DateTimeParseException ex) {
            statusLabel.setText("Enter the date as YYYY-MM-DD.");
        } catch (NumberFormatException ex) {
            statusLabel.setText("Rating and read count must be whole numbers.");
        } catch (IOException ex) {
            statusLabel.setText("Book added, but saving failed.");
            ex.printStackTrace();
        }
    }

    // Clearing the form and resetting the default values
    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        originStoryArea.setText("");
        dateAddedField.setText(LocalDate.now().toString());
        ratingField.setText("0");
        readCountField.setText("0");
        coverImageField.setText("");
        coverPreview.setIcon(null);
        coverPreview.setText("No cover selected");
    }

    // Displaying all books and their details
    private void showAllBooks() {
        StringBuilder result = new StringBuilder();

        for (Book book : library.getBooksSnapshot()) {
            result.append("Title: ").append(book.getTitle()).append("\n")
                    .append("Author: ").append(book.getAuthor()).append("\n")
                    .append("Origin story: ").append(book.getOriginStory()).append("\n")
                    .append("Date added: ").append(book.getDateAdded()).append("\n")
                    .append("Rating: ").append(book.getRating()).append("\n")
                    .append("Read count: ").append(book.getReadCount()).append("\n")
                    .append("Cover image: ").append(book.getCoverImage()).append("\n")
                    .append("----------------------------------------\n");
        }

        // Displaying a message when the library is empty
        if (result.length() == 0) {
            outputArea.setText("No books in the library.");
        } else {
            outputArea.setText(result.toString());
        }
    }

    // Finding and displaying a book using its title
    private void handleSearch() {
        String title = titleField.getText().trim();

        // Requiring a title to search for
        if (title.isEmpty()) {
            statusLabel.setText("Enter a title to search.");
            return;
        }

        Book match = library.findByTitle(title);

        // Displaying the matching book or reporting that it was not found
        if (match == null) {
            outputArea.setText("Book not found.");
            statusLabel.setText("Search completed: not found.");
        } else {
            outputArea.setText(
                    "Title: " + match.getTitle() + "\n"
                            + "Author: " + match.getAuthor() + "\n"
                            + "Origin story: " + match.getOriginStory() + "\n"
                            + "Date added: " + match.getDateAdded() + "\n"
                            + "Rating: " + match.getRating() + "\n"
                            + "Read count: " + match.getReadCount() + "\n"
                            + "Cover image: " + match.getCoverImage());

            // Showing the matching book's cover preview
            updateCoverPreview(match.getCoverImage());
            statusLabel.setText("Book found.");
        }
    }
}
