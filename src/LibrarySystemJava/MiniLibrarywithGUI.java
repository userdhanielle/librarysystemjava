/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package LibrarySystemJava;

/**
 *
 * @author admin
 */
import java.util.ArrayList;
import java.util.Stack;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JOptionPane;



public class MiniLibrarywithGUI {
    
    public static ArrayList<Book> shelf = new ArrayList<>();
    public static Stack<Book> bookStack = new Stack<>(); 
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        boolean keepGoing = true;

        do {
            System.out.println("WELCOME TO MY MINI LIBRARY!\n1. Add a book\n2. Search for a book.\n3. List of all books.\n4. Remove a book\n5. View recently added book.\n6. Exit the library. ");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter book title: ");
                    String booktitle = scanner.nextLine();
                    System.out.println("Author name: ");
                    String author = scanner.nextLine();
                    shelf.add(new Book(booktitle, author));
                    bookStack.add(new Book(booktitle, author));
                    System.out.println("Book added successfully!");
                    break;
                case 2:
                    System.out.println("Enter book title to search: ");
                    String booksearch = scanner.nextLine();
                    boolean found = false;
                    for (Book book : shelf) {
                        if (book.title.equalsIgnoreCase(booksearch)) {
                            System.out.println("Found it!" + booksearch + " is in the library!");
                            found = true;
                            }
                        } if (!found){
                    System.out.println("Oh no!" + booksearch + " is not here :(");
                    }
                    break;
                case 3:
                    System.out.println("Here are all the books in my mini library!");
                    for (Book book : shelf){
                        System.out.println("- "+ book);
                    }
                    break;
                case 4:
                    System.out.println("Enter book title to remove: ");
                    String bookremove = scanner.nextLine();
                    boolean remove = false;
                    for (int i = 0; i < shelf.size(); i++){
                        if (shelf.get(i).title.equalsIgnoreCase(bookremove)) {
                            Book top = bookStack.peek();
                            if (top.getTitle().equalsIgnoreCase(bookremove)) {
                                shelf.remove(i);
                                bookStack.pop();
                            }
                            System.out.println("Book removed successfully!");
                            remove = true;
                            break;
                        }

                    }
                     if (!remove) {
                        System.out.println("Book does not exist.");
                        }
                    break;
                case 5:
                    if(bookStack.isEmpty()){
                        System.out.println("There's no book added in your mini library, yet.");
                    } else{
                        Book recentBook = bookStack.peek();
                        System.out.println("The recently added book was:"+ recentBook.getTitle()+ " by "+ recentBook.getAuthor() + ".");
                    }
                    break;
                case 6:
                    System.out.println("Bye!");
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");

            }
            if (choice >= 1 && choice <= 5){
            System.out.println("Would you like to do another action? Type Yes or No: ");
            String again = scanner.nextLine();
                if (!again.equalsIgnoreCase("yes")) {
                    System.out.println("Bye! Thanks for visiting the library!");
                    keepGoing = false;
                    }
            }
        } while (keepGoing);
    }

    public static void addBookToDatabase(String title, String author) {
    try {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, title);
        stmt.setString(2, author);
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
        }
    }
    
    public static void deleteBook(String title, String author) {
    try {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM books (title, author) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, title);
        stmt.setString(2, author);
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
        }
    }
    
    
    public static Book getLatestBook() {
    try {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM books ORDER BY id DESC LIMIT 1";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            return new Book(rs.getString("title"), rs.getString("author"));

        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
    }
    
    public static List<Book> getAllBooks() {
    List<Book> books = new ArrayList<>();
    try {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM books ORDER BY title ASC";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("id");
            String title = rs.getString("title");
            String author = rs.getString("author");

            books.add(new Book(id, title, author));
        }
    } catch (Exception e) {
        e.printStackTrace();
            }
    return books;
}
    
    public static List<Book> searchBooks(String keyword) {
    List<Book> books = new ArrayList<>();

    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT title, author FROM books WHERE title LIKE ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, "%" + keyword + "%");

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            String title = rs.getString("title");
            String author = rs.getString("author");
            books.add(new Book(title, author));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return books;
}

}




    
