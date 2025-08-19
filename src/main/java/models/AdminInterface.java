package models;

import java.util.Scanner;


import static models.Main.db;

public class AdminInterface {
    private final Library library = Library.getInstance();

    public void welcome() {
        System.out.println("--------Welcome to the Library Management System--------");
        options();
    }

    public void options() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n------Admin Menu------");
            System.out.println("1) Add a book");
            System.out.println("2) Remove a book");
            System.out.println("3) View all books");
            System.out.println("4) View all users");
            System.out.println("5) Notification");
            System.out.println("6) Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    viewBooks();
                    break;
                case 4:
                    viewUsers();
                    break;
                case 5:
                    db.notifySystem();
                    break;
                case 6:
                    System.out.println("Exiting Admin Menu. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addBook() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter book title: ");
        String title = input.nextLine();

        System.out.print("Enter book author: ");
        String author = input.nextLine();

        System.out.print("Enter book year: ");
        int year = input.nextInt();

        LibraryItem newBook = LibraryItemFactory.createItem("Book",title, author, year);
        library.addItem(newBook);

        System.out.println("Book added successfully!");
    }

    private void removeBook() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the title of the book to remove: ");
        String title = input.nextLine();
        System.out.println("Enter the author of the book to remove: ");
        String author = input.nextLine();
        library.remove(title, author);
    }

    private void viewBooks() {
        System.out.println("\n------All Books in the Library------");
        library.getBooks();
    }
    private void viewUsers() {
        System.out.println("\n------All Users in the Library------");
        library.getUsers();
    }
}
