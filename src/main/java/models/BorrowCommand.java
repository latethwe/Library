package models;

import static models.Main.db;

// Behavioral: Command Pattern
interface Command {
    void execute();
    void undo();
}

public class BorrowCommand implements Command {
    private LibraryItem item;

    public BorrowCommand(LibraryItem item) {
        this.item = item;
    }

    @Override
    public void execute() {
        boolean is = db.updateUser(UserInterface.email,item.getTitle(),item.getAuthor(),"execute");
        if(is) {
            db.updateAv("books", item.getTitle(), item.getAuthor(), "false");
            System.out.println("Borrowed: " + item.getTitle());
        }
    }


    @Override
    public void undo() {
        boolean is = db.updateUser(UserInterface.email,item.getTitle(),item.getAuthor(),"undo");
        if(is) {
            db.updateAv("books", item.getTitle(), item.getAuthor(), "true");
            System.out.println(" returned " + item.getTitle());
        }
    }
}
