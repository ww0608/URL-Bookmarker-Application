# URL-Bookmarker-Application
A Java-based Graphical User Interface (GUI) application designed to help users efficiently organize, manage, and export their favorite web links.

## Team Details
- **Team Members**:
  - Teh Feng Yue
  - Teh Wen Wen

# Key Features
- Full CRUD Functionality: Add, search, edit, and delete bookmarks with ease.
- Categorized Management: Organize bookmarks into categories like Music, Video, Social Media, Education, and Gaming.
- Advanced Navigation: Use "Previous" and "Next" buttons to cycle through bookmarks specifically within a selected category.
- Export to HTML: Automatically generate an organized bookmarks.html file and open it in your default web browser for easy viewing.
- Persistent Storage: Bookmarks are saved to and loaded from a bookmarks.txt file using Java File I/O (FileWriter/Scanner), ensuring your data is kept after closing the app.

# Technical Implementation
Class Structure (MVC Pattern)
- The project follows a structured approach to separate the logic from the interface:Bookmark (Model): Stores the title, description, category, and URL for each entry.
- BookmarkController (Controller): Handles the core logic, including searching, filtering, and file management.
- BookmarkUI (View): Built with Java Swing, featuring JDialogs for input, JComboBox for filtering, and JOptionPane for user feedback.
- Bookmark_Constant (Interface): Defines fixed window dimensions for consistent layout.

# Core Java Concepts Used
- GUI Components: JFrame, JPanel, JTextArea, JTextField, and JButton.
- Collection Framework: Uses ArrayList to manage dynamic data.
- File I/O: FileWriter, PrintWriter, FileReader, and Scanner.
- Event Handling: ActionListener for responsive button interactions.
