import java.util.*;
import javax.swing.*;
public class User {
    
    //fields
    private ArrayList<Book> borrowed;
    private String name;
    private int ID;
    
    public User(String name, int ID){//constructor
        this.name = name;
        this.ID = ID;
        this.borrowed = new ArrayList<>();
    }
    //getters
    public String getName(){
        return name;
    }
    public int getID(){
        return ID;
    }
    public ArrayList<Book>getBorrowed(){
        return borrowed;
    }
    //setters
    public void setName(String name){
        this.name=name;
    }
    public void setID(int ID){
        this.ID=ID;
    }
    public void borrowBook(Book b){
        if(b.getIsAvailable()){
            borrowed.add(b);
          b.setIsAvailable(false);
          JOptionPane.showMessageDialog(null,name+"borrowed"+b.getTitle());
        }else{
            JOptionPane.showMessageDialog(null, "not available");
        }
    }
    public void returnBook(Book b){
        if(borrowed.contains(b)){
            borrowed.remove(b);
            b.setIsAvailable(true);
            JOptionPane.showMessageDialog(null,name + "returned" + b.getTitle());
        }else{
            JOptionPane.showMessageDialog(null,"u dont have"+ b.getTitle()+"borrowed");
        }
        
    }
    @Override
public String toString() {
    return "User Name: " + name + ", ID: " + ID + ", Borrowed Books: " + borrowed.size();
}
}