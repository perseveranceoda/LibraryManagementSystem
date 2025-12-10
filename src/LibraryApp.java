import java.util.*;
import javax.swing.*;
public class LibraryApp{
    public static void main (String[]args){
        Library lib =  new Library();
        
        boolean running = true;

while (running) {
    String menu = JOptionPane.showInputDialog(
            "LIBRARY MENU\n" +
            "1. Add Book\n" +
            "2. Add User\n" +
            "3. Display Books\n" +
            "4. Borrow Book\n" +
            "5. Return Book\n" +
            "6. Exit"
    );

    if (menu == null) { 
        running = false; 
        break;
    }

    int choice = Integer.parseInt(menu);

    switch (choice) {
        case 1:
            String title = JOptionPane.showInputDialog("Enter book title");
            String author = JOptionPane.showInputDialog("Enter author");
            
            Book b = new Book(title, author, true);  
            lib.addBook(b);
            break;

        case 2:
            lib.addUser("", 0);
            break;

        case 3:
            lib.displayBooks();
            break;

        case 4:
            int userID = Integer.parseInt(JOptionPane.showInputDialog("Enter user ID"));
            title = JOptionPane.showInputDialog("Enter book title");

            lib.borrowBook(userID, title);

            break;

        case 5:
            userID = Integer.parseInt(JOptionPane.showInputDialog("Enter user ID"));
            title = JOptionPane.showInputDialog("Enter book title");

            lib.returnBook(userID, title);

            break;

        case 6:
            running = false;
            break;

        default:
            JOptionPane.showMessageDialog(null, "Invalid option");
    }
}
    }
}