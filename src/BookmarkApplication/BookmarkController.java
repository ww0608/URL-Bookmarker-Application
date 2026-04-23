package BookmarkApplication;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;

public class BookmarkController {
    ArrayList<Bookmark> bookmarks;
    int index = 0;//Keep tracking the bookmarks numbering
    
    public BookmarkController(){
        bookmarks = new ArrayList<>();//Create the array list
    }

    public ArrayList<Bookmark> getWholeList() {
        return bookmarks;
    }
    
    public void setIndex(int currentIdex) {
        if (currentIdex >= 0 && currentIdex < bookmarks.size()) {
            index = currentIdex;
        }
    }
        
    /**
     * Load bookmarks from file "bookmarks.txt"
     * @throws Exception 
     */
    public void loadFile() throws Exception {
        //bookmarks.clear();
        FileReader fr = new FileReader("bookmarks.txt");
        Scanner sc = new Scanner(fr);
            
        while (sc.hasNextLine()) {
            //Reads a line and splits it into (title; description; category; URL) using the ; as separator
            String[] bookmarkDetails = sc.nextLine().split(";"); 
            if (bookmarkDetails.length == 4) {
                //bookmarkDetails[0] = title; bookmarkDetails[1] = description; bookmarkDetails[2] = category ; bookmarkDetails[3] = URL
                bookmarks.add(new Bookmark(bookmarkDetails[0], bookmarkDetails[1], bookmarkDetails[2], bookmarkDetails[3]));
            }         
        }
    }    

    /**
     * Save added bookmarks to file "bookmarks.txt"
     */
    public void saveFile() {
        try {
            FileWriter fw = new FileWriter("bookmarks.txt");
            PrintWriter pw = new PrintWriter(fw);
            
            for (Bookmark b : bookmarks) {
                pw.println(b.getTitle() + ";" + b.getDescription() + ";" + b.getCategory() + ";" + b.getURL());
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Failed to save the bookmarks.");
        }
    }
    
    /**
     * Add new bookmark
     * @param b bookmark object with (title, description, category, URL)
     */
    public void addBookmark(Bookmark b) {
        bookmarks.add(b);
        index = bookmarks.size() - 1;
        saveFile();
    }

    /**
     * get bookmark at current position index
     * @return bookmark at position index
     */
    public Bookmark getCurrentBookmark() {
        if (bookmarks.isEmpty()) 
            return null;
        else
            return bookmarks.get(index);
    }
    
    /**
     * get next bookmark in selected category
     * @param category 
     * @return next bookmark in selected category
     */
    public Bookmark getNextInCategory(String category) {
        for (int i = index + 1; i < bookmarks.size(); i++) {
            Bookmark bm = bookmarks.get(i);
            String categoryBm = bm.getCategory();
            if (categoryBm.equalsIgnoreCase(category)) {
                index = i;
                return bm;
            }
        }
        return null;
    }

    /**
     * get previous bookmark in selected category
     * @param category
     * @return previous bookmark in selected category
     */
    public Bookmark getPreviousInCategory(String category) {
        for (int i = index - 1; i >= 0; i--) {
            Bookmark bm = bookmarks.get(i);
            String categoryBm = bm.getCategory();
            if (categoryBm.equalsIgnoreCase(category)) {
                index = i;
                return bm;
            }
        }
        return null;
    }
    
    /**
     * Delete bookmark at current position index
     */
    public void deleteCurrent() {
        if (!bookmarks.isEmpty()) {
            bookmarks.remove(index);
            if (index >= bookmarks.size()) index = bookmarks.size() - 1; // prevent IndexOutOfBoundsException
            saveFile();
        }
    }
    
    /**
     *  Edit bookmark at current position index
     * @param updated: new edited Bookmark object that will replace existing bookmark at current index 
     */
    public void editCurrent(Bookmark updated) {
        if (!bookmarks.isEmpty()) {
            bookmarks.set(index, updated);
            saveFile();
        }
    }

    /**
     * Search bookmark by title
     * @param target: search target 
     * @return search result
     */
    public String search(String target) {
        for (Bookmark bm : bookmarks) {
            if (bm.getTitle().equalsIgnoreCase(target) || (bm.getURL().equalsIgnoreCase(target))) {
                return bm.toString(); // Return the entire bookmark details if found
            }
        }
        return null; // Return message if not found
    }   
       
    /**
     * Export bookmarks to HTML file "bookmarks.html"
     */
    public void exportToHTML() {
        try {
            FileWriter fw = new FileWriter("bookmarks.html");
            PrintWriter pw = new PrintWriter(fw);

            pw.println("<!DOCTYPE html>");
            pw.println("<html><head><title>Bookmarks</title></head><body>");
            pw.println("<h1>Bookmarks List</h1>");

            String[] category = {"Music", "Video", "Social Media", "Education", "Gaming"}; // your category array

            for (String cat : category) {
                // Check if category has any bookmarks
                boolean hasRecords = false;
                for (Bookmark b : bookmarks) {
                    if (b.getCategory().equalsIgnoreCase(cat)) {
                        hasRecords = true;
                        break;  
                    }
                }
                // Only print category if it has bookmarks
                if (hasRecords) {
                    pw.println("<h2>" + cat + "</h2>");
                    pw.println("<ol>");
                    for (Bookmark b : bookmarks) {
                        if (b.getCategory().equalsIgnoreCase(cat)) {
                            pw.println("<li><a href='" + b.getURL() + "'>" + b.getTitle() + "</a> - " + b.getDescription() + "</li>");
                        }
                    }
                    pw.println("</ol><hr>");
                }
            }
            pw.println("</body></html>");
            pw.close();
        } catch (Exception e) {
            System.out.println("Error exporting bookmarks: " + e.getMessage());
        }
    }
}