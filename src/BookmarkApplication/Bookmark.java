package BookmarkApplication;

public class Bookmark {
    private String title;
    private String description;
    private String category;
    private String url;
    
    //constructor
    public Bookmark(String t, String desc, String cat, String u){
        title = t;
        description = desc;
        category = cat;
        url = u;
    }
    
    //Accessor / Getter method
    public String getTitle() {return title;}
    public String getDescription() {return description;}
    public String getCategory() {return category;}
    public String getURL() {return url;}
    
    //Mutator / Setter method
    public void setTitle(String t) {title = t;}
    public void setDescription(String desc) {description = desc;}
    public void setCategory(String cat) {category = cat;}
    public void setURL(String u) {url = u;}
    
    //toString override
    @Override
    public String toString(){
        return "Title: " + title + "\nDescription: " + description + "\nCategory: " + category + "\nURL: " + url;
    }
}
