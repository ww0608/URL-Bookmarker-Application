package BookmarkApplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;

interface Bookmark_Constant {
    final int MAINFRAME_WIDTH = 600;
    final int MAINFRAME_HEIGHT = 200;  
    final int MANAGEFRAME_WIDTH = 500;
    final int MANAGEFRAME_HEIGHT = 250;
}

public class BookmarkUI extends JFrame implements Bookmark_Constant, ActionListener{ 
   ImageIcon searchIcon, editIcon, deleteIcon;
   JFileChooser htmlChosen;
   JPanel pnlSearch, pnlAction, pnlInput, pnlHeaderManage, pnlMainManage, pnlFooterManage;
   JDialog jdlManage;   
   JTextArea jtaBookmark;
   JTextField jtfSearch, jtfTitle, jtfDescription, jtfURL;
   JLabel jlbSearch, jlbTitle, jlbDescription, jlbCategory, jlbURL; 
   JButton jbtSearch, jbtAdd, jbtManage, jbtExport, jbtEdit, jbtDelete, jbtPrevious, jbtNext;    
   JComboBox jcbCategoryInput, jcbCategoryManage;
   String category[] = {"Music", "Video", "Social Media", "Education", "Gaming"}; //Intialise ComboBox
   
   BookmarkController controller; 
   
    public BookmarkUI (String title) throws Exception {
        super(title);
        controller = new BookmarkController();
        controller.loadFile(); //if not called previous records will be override when adding new bookmark
        showMainPage();
        
        //provide basic windows details
        setSize(MAINFRAME_WIDTH, MAINFRAME_HEIGHT);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void showMainPage(){
        //Create GUI elements
        pnlSearch = new JPanel();
        pnlAction = new JPanel();

        jlbSearch = new JLabel("Search title or URL: ");
        searchIcon = new ImageIcon("search.png");
        jlbSearch.setIcon(searchIcon);
        jtfSearch = new JTextField(40);
        
        jbtSearch = new JButton("Search");
        jbtAdd = new JButton("Add");
        jbtManage = new JButton("Manage");
        jbtExport = new JButton("Export");

        //Add GUI elements
        pnlSearch.add(jlbSearch);
        pnlSearch.add(jtfSearch);
        add(pnlSearch, BorderLayout.CENTER);
        
        pnlAction.add(jbtSearch);
        pnlAction.add(jbtAdd);
        pnlAction.add(jbtManage);
        pnlAction.add(jbtExport);
        add(pnlAction, BorderLayout.SOUTH);
        
        //Add listener to GUI element
        jbtSearch.addActionListener(this);
        jbtAdd.addActionListener(this);
        jbtManage.addActionListener(this);
        jbtExport.addActionListener(this);
    }
    
    public void createInputPanel (){
        pnlInput = new JPanel(new GridLayout(4, 2));
        pnlInput.add(jlbTitle);           pnlInput.add(jtfTitle);
        pnlInput.add(jlbDescription);     pnlInput.add(jtfDescription);
        pnlInput.add(jlbCategory);        pnlInput.add(jcbCategoryInput);        
        pnlInput.add(jlbURL);             pnlInput.add(jtfURL);    
    }
    
    public void showAddPanel(){
        showInputField(null);
        createInputPanel();
        
        int result = JOptionPane.showConfirmDialog(this, pnlInput, "Add New Bookmark", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Bookmark addedBm = new Bookmark(
                jtfTitle.getText(),
                jtfDescription.getText(),
                (String)jcbCategoryInput.getSelectedItem(),
                jtfURL.getText()
            );
            if (!showInputError()) 
                return;
            controller.addBookmark(addedBm);
            JOptionPane.showMessageDialog(this, "Bookmark is added successfully.", "Message", JOptionPane.INFORMATION_MESSAGE);
            showBookmarkDetails(addedBm);
            }
    }
    
    public void showEditPanel(){
        Bookmark old = controller.getCurrentBookmark();
        if (old == null) {
            JOptionPane.showMessageDialog(this, "No bookmark selected to edit.");
            return;
        }
        showInputField(old);
        createInputPanel();
       
        int result = JOptionPane.showConfirmDialog(this, pnlInput, "Edit Bookmark", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Bookmark editedBm = new Bookmark(
                jtfTitle.getText(),
                jtfDescription.getText(),
                (String)jcbCategoryInput.getSelectedItem(),
                jtfURL.getText()
            );
            if (!showInputError()) 
                return;
            controller.editCurrent(editedBm);
            JOptionPane.showMessageDialog(this, "Bookmark is edited successfully.", "Message", JOptionPane.INFORMATION_MESSAGE);
            showBookmarkDetails(editedBm);
            String selectedCategory = (String) jcbCategoryManage.getSelectedItem();
            showSelectedList(selectedCategory);

        }
    }    
    
    public void showInputField(Bookmark existingBookmark){
        jlbTitle= new JLabel("Title: ");
        jlbDescription= new JLabel("Description: ");
        jlbCategory = new JLabel("Category: ");
        jlbURL= new JLabel("URL: ");
        jtfTitle = new JTextField(25);
        jtfDescription = new JTextField(25);
        jcbCategoryInput = new JComboBox(category);
        jtfURL = new JTextField(25);
        
        if (existingBookmark != null) {
            jtfTitle.setText(existingBookmark.getTitle());
            jtfDescription.setText(existingBookmark.getDescription());
            jcbCategoryInput.setSelectedItem(existingBookmark.getCategory());
            jtfURL.setText(existingBookmark.getURL());
        }
    }
    
    public boolean showInputError() {
        if (jtfTitle.getText().isEmpty() || jtfDescription.getText().isEmpty() || jtfURL.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }      
    
    public void showManageDialog(){
        //Create GUI elements//   
        jdlManage = new JDialog(this, "Manage Bookmarks", true);        
        pnlHeaderManage = new JPanel();
        pnlHeaderManage.setLayout(new GridLayout(1, 4, 10, 25));
        pnlMainManage = new JPanel();
        pnlFooterManage = new JPanel();        
        
        jtaBookmark = new JTextArea(9,50);
        jtaBookmark.setEditable(false);
        jcbCategoryManage = new JComboBox(category);
        jbtEdit = new JButton("Edit");
        editIcon = new ImageIcon("edit.png");
        jbtEdit.setIcon(editIcon);
        jbtDelete = new JButton("Delete");
        deleteIcon = new ImageIcon("delete.png");
        jbtDelete.setIcon(deleteIcon);
        jbtPrevious= new JButton("Previous");
        jbtNext= new JButton("Next");
        
        //Add GUI elements//
        pnlHeaderManage.add(jcbCategoryManage);
        pnlHeaderManage.add(new JLabel()); //for alignment
        pnlHeaderManage.add(jbtEdit);
        pnlHeaderManage.add(jbtDelete);
        jdlManage.add(pnlHeaderManage, BorderLayout.NORTH);
        pnlMainManage.add(jtaBookmark);
        jdlManage.add(pnlMainManage, BorderLayout.CENTER);
        pnlFooterManage.add(jbtPrevious);
        pnlFooterManage.add(jbtNext);
        jdlManage.add(pnlFooterManage, BorderLayout.SOUTH);        
        
        //Add listener to GUI element//
        jcbCategoryManage.addActionListener(this);
        String selectedCategory = (String) jcbCategoryManage.getSelectedItem(); // first category auto slected and show bookamrk in main panel
        showSelectedList(selectedCategory);        
        jbtPrevious.addActionListener(this);
        jbtNext.addActionListener(this);
        jbtEdit.addActionListener(this);
        jbtDelete.addActionListener(this);
        
        //Set dialog details//
        jdlManage.setSize(MANAGEFRAME_WIDTH, MANAGEFRAME_HEIGHT);
        jdlManage.setVisible(true);
    }
    
    public void showBookmarkDetails(Bookmark bm) {
        if (bm != null) {
            jtaBookmark.setText("Title: " + bm.getTitle() + "\n"
                                + "Description: " + bm.getDescription() + "\n"
                                + "URL: " + bm.getURL() + "\n"
                                + "Category: " + bm.getCategory());
        }
    }

    public void showSelectedList(String selectedCategory){    
        ArrayList<Bookmark> wholeBookmarkList = controller.getWholeList();
        for (int i = 0; i < wholeBookmarkList.size(); i++) {
            Bookmark bm = wholeBookmarkList.get(i); // get i-th bookmark from the wholeBookmarkList and store it in the variable bm
            if (bm.getCategory().equals(selectedCategory)) {
                showBookmarkDetails(bm);
                controller.setIndex(i);
                return; // Show first match only
            }
        }
        jtaBookmark.setText("No bookmarks are added in this category yet.");
    }            
    
    public void openExportedFile(){
        JOptionPane.showMessageDialog(this, "All bookmarks are exported to \"bookmarks.html\" successfully");        
        try {
            htmlChosen = new JFileChooser("./bookmarks.html");
            int option = htmlChosen.showOpenDialog(this);
              if (option == JFileChooser.APPROVE_OPTION) {
                File selectedFile = htmlChosen.getSelectedFile();                
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().browse(selectedFile.toURI());
                    } else {
                        JOptionPane.showMessageDialog(this, "Desktop is not supported on this platform.");
                    }
                }        
        } catch(Exception ex){} 
    }
    
    
    @Override
    public void actionPerformed (ActionEvent e) {
        if (e.getSource() == jbtAdd) {
            showAddPanel();
        }    
        if (e.getSource() == jbtManage) {
            showManageDialog();
        }         
        if (e.getSource() == jcbCategoryManage) {
            String selectedCategory = (String) jcbCategoryManage.getSelectedItem();        
            showSelectedList(selectedCategory);
        }
        if (e.getSource() == jbtNext) {
            String selectedCategory = (String) jcbCategoryManage.getSelectedItem();
            Bookmark nextBm = controller.getNextInCategory(selectedCategory);

            if (nextBm != null)
                showBookmarkDetails(nextBm);
            else
                JOptionPane.showMessageDialog(this, "No more bookmarks in this category.");
        }
        if (e.getSource() == jbtPrevious) {
            String selectedCategory = (String) jcbCategoryManage.getSelectedItem();
            Bookmark prevBm = controller.getPreviousInCategory(selectedCategory);

            if (prevBm != null)
                showBookmarkDetails(prevBm);
            else
                JOptionPane.showMessageDialog(this, "This is the first bookmark in this category.");
        }
        if (e.getSource() == jbtEdit){
            showEditPanel();
        }
        if (e.getSource() == jbtDelete){
            controller.deleteCurrent();
            showBookmarkDetails(controller.getCurrentBookmark());
        }
        if (e.getSource() == jbtSearch){
            String target = jtfSearch.getText();
            if (target != null) {
                String result = controller.search(target);
                if (result != null) {
                    JOptionPane.showMessageDialog(this, result, "Search Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Bookmark not found.", "Search result", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }   
        if (e.getSource() == jbtExport) {
            controller.exportToHTML();
            openExportedFile();
        }
    }    
}


