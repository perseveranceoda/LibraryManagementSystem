
public class Book{
    
    // encapsulation to protect book data(fields)
    private String title;
    private String author;
    private boolean isAvailable;
    
    //implemented a parameterized constructor
    public Book(String title,String author,boolean isAvailable){
        this.title=title;
        this.author=author;
        this.isAvailable=isAvailable;
        
    }
    //getters methods
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }
    //setters methods
    public void setTitle(String title){
        this.title=title;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }
    
    @Override
public String toString() {
    return "Title: " + title + ", Author: " + author + ", Available: " + isAvailable;
}
    
}
