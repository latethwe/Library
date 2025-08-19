package models;


import static models.Main.db;


interface SearchStrategy {
    void search(String query);
}

public class SearchByTitle implements SearchStrategy {
    @Override
    public void search(String query) {
        db.selectData("books", "title", query);
    }
}

class SearchByAuthor implements SearchStrategy {
    @Override
    public void search(String query) {
        db.selectData("books", "author", query);
    }
}
