package models;

import java.util.ArrayList;
import java.util.List;

import static models.Main.db;

// Structural: Composite Pattern
public class LibraryCollection extends LibraryItem {
    private List<LibraryItem> items = new ArrayList<>();

    public void addItem(LibraryItem item) {
        db.insertData("books", "title, author, year, isAvailable", "?, ?, ?, ?", new Object[]{item.getTitle(),item.getAuthor(),item.getYear(),"true"});
    }

    public void removeItem(String title, String author) {
        db.deleteData("books","title", "author", title, "'" +author + "'");
    }

    @Override
    public void display() {
        db.all("books");
    }
}
