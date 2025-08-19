package models;

import java.util.*;
import java.util.stream.Collectors;

import static models.Main.db;

// Creational: Singleton Pattern
public class Library {
    private static Library instance;
    LibraryCollection collection = new LibraryCollection();


    public static Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    public void addItem(LibraryItem item) {
        collection.addItem(item);
    }
    public boolean addUser(String login, String password, String email){
        return db.addUser("users","login, password, email, history", "?, ?, ?, ?", new Object[]{login,password,email, ""});
    }


    public void getBooks() {
        collection.display();
    }
    public void getUsers() {
        db.all("users");
    }
    public void remove(String title, String author){
        collection.removeItem(title, author);
    }
    public LibraryItem search(String title, String author, String met){
        return db.selectBook(title, author, met);
    }
    public void userHistory(String email){
        db.displayHistory("users","email",email);
    }
}

// Creational: Factory Method
abstract class LibraryItem {
    private String title;
    private String author;
    private int year;

    public LibraryItem( String title,String author ,int year) {
        this.title = title;
        this.year = year;
        this.author = author;
    }

    public LibraryItem() {

    }


    public String getTitle() {
        return title;
    }
    public int getYear() {
        return year;
    }
    public String getAuthor(){
        return author;
    }

    public abstract void display();
}

class Book extends LibraryItem {


    public Book(String title, String author, int year) {
        super(title, author, year);
    }



    @Override
    public void display() {
        System.out.println("Book: " + getTitle() + " by " + getAuthor() + " in " + getYear());
    }
}

class LibraryItemFactory {
    public static LibraryItem createItem(String type, String title, String author, int year) {
        if ("Book".equalsIgnoreCase(type)) {
            return new Book(title, author, year);
        }
        throw new IllegalArgumentException("Unknown item type");
    }
}
