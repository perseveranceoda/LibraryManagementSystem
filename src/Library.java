import java.util.*;
import javax.swing.*;
public class Library{
    
    //collextion of books/ initialise the list
    private ArrayList<Book> books;
    private ArrayList<User> users;
    
    //constructor
    public Library(){
        books = new ArrayList<>();
        users = new ArrayList<>();
        
    }
    
    //method to add a book
    public void addBook(Book b){
        books.add(b);
        JOptionPane.showMessageDialog(null,"book added: "+ b.getTitle());
    }
    public void displayBooks(){
        for(Book b:books){
            JOptionPane.showMessageDialog(null, b);
        }
    }
    
    //method to add user
    public void addUser(String name, int ID){
        name = JOptionPane.showInputDialog("enter name");
        String input2 = JOptionPane.showInputDialog("enter ID");
        ID = Integer.parseInt(input2);
        
        User newUser = new User(name,ID);
        users.add(newUser);
        JOptionPane.showMessageDialog(null,"user added"+name);
    }
    
    //method to borrow a book
    public void borrowBook(int userID, String title){
        User foundUser = null;
        Book foundBook = null;
        
        //finding user
        for(User input:users){
            if (input.getID()== userID){
                foundUser = input;
                break;
            }
        
    }
     //finding book
     for(Book b: books){
         if (b.getTitle().equalsIgnoreCase(title)){
             foundBook = b;
         }
     }
     //checking if both exist
     if (foundUser == null){
         JOptionPane.showMessageDialog(null,"user not found");
         return;
     }
     if (foundBook == null){
         JOptionPane.showMessageDialog(null, "book not found");
         return;
     }
     //check availability
     if (!foundBook.getIsAvailable()){
         JOptionPane.showMessageDialog(null, "book already borrowed");
         return;
     }
     //mark as borrowed
     foundBook.setIsAvailable(false);
     foundUser.getBorrowed().add(foundBook);
     JOptionPane.showMessageDialog(null,foundUser.getName()+ "has borrowed"+ foundBook.getTitle());
    }
    
    //method to return book
    public void returnBook(int userID, String title) {
    User foundUser = null;

    // find user
    for (User input : users) {
        if (input.getID() == userID) {
            foundUser = input;
            break;
        }
    }

    if (foundUser == null) {
        JOptionPane.showMessageDialog(null, "User not found.");
        return;
    }

    // find book in user's borrowed list
    Book foundBook = null;

    for (Book b : foundUser.getBorrowed()) {
        if (b.getTitle().equalsIgnoreCase(title)) {
            foundBook = b;
            break;
        }
    }

    if (foundBook == null) {
        JOptionPane.showMessageDialog(null, "This user did not borrow that book.");
        return;
    }

    // return logic
    foundBook.setIsAvailable(true);
    foundUser.getBorrowed().remove(foundBook);

    JOptionPane.showMessageDialog(null,
        foundUser.getName() + " has returned " + foundBook.getTitle());
}
}