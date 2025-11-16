/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LibrarySystemJava;

/**
 *
 * @author admin
 */
public class Book {
    private int id;
    String title;
    String author;
    

    Book (int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
    }
    Book (String title, String author){
        this.title = title;
        this.author = author;
    }
    
    @Override
    public String toString() {
        return "\"" + title + "\" by " + author;
    }
    public int getID(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Book book = (Book) obj;
        return title.equalsIgnoreCase(book.title) && author.equalsIgnoreCase(book.author);
    }

    @Override
    public int hashCode() {
        return title.toLowerCase().hashCode() + author.toLowerCase().hashCode();
    }
}
    