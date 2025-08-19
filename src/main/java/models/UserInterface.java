package models;

import java.util.Scanner;

import static models.Main.db;

public class UserInterface {
    private final Library library = Library.getInstance();
    static String email;

    public void welcome() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------Welcome to the Library Management System--------");
        while (true) {
            System.out.println("1) Registration");
            System.out.println("2) Login");
            int in = sc.nextInt();
            if(in==1){
                System.out.println("Login: ");
                String login = sc.next();
                System.out.println("Password: ");
                String pass = sc.next();
                System.out.println("Email: ");
                email = sc.next();
                boolean is = library.addUser(login, pass, email);
                if(is){
                    System.out.println("Welcome!!!");
                    break;
                }
                else{
                    System.out.println("this email already exists");
                }
            }
            else if(in==2) {
                System.out.print("Input email: ");
                email = sc.next();
                System.out.print("Input password: ");
                String password = sc.next();
                boolean is = db.selectUser(email, password);
                if (is) {
                    System.out.println("Correct!");
                    break;
                } else {
                    System.out.println("Incorrect!");
                }
            }
            else{
                System.out.println("Choose!!!");
            }
        }
        options();
    }

    public void options() {
        while (true) {
            System.out.println("\n------User Menu------");
            System.out.println("1) Search a book");
            System.out.println("2) Borrow a book");
            System.out.println("3) Return a book");
            System.out.println("4) My history");
            System.out.println("5) Exit");
            Scanner input = new Scanner(System.in);

            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    searchMenu();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    showHistory();
                    break;
                case 5:
                    System.out.println("Thank you for using the Library Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void searchMenu() {
        System.out.println("\n------Search Menu------");
        System.out.println("1) Search a book by title");
        System.out.println("2) Search a book by author");
        Scanner input = new Scanner(System.in);

        int searchChoice = input.nextInt();
        input.nextLine(); // Consume the newline

        switch (searchChoice) {
            case 1:
                System.out.print("Enter the title of the book: ");
                String title = input.nextLine();
                SearchStrategy searchByTitle = new SearchByTitle();
                searchByTitle.search(title);
                break;
            case 2:
                System.out.print("Enter the author of the book: ");
                String author = input.nextLine();
                SearchStrategy searchByAuthor = new SearchByAuthor();
                searchByAuthor.search(author);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void borrowBook() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the title of the book to borrow: ");
        String title = input.nextLine();

        System.out.print("Enter the author of the book to borrow: ");
        String author = input.nextLine();

        LibraryItem bookToBorrow = library.search(title, author, "execute");

        if (bookToBorrow == null) {
            System.out.println("Book isn't available or not found!");
            return;
        }

        BorrowCommand borrowCommand = new BorrowCommand(bookToBorrow);
        borrowCommand.execute();
    }

    private void returnBook() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the title of the book to return: ");
        String title = input.nextLine();

        System.out.print("Enter the author of the book to return: ");
        String author = input.nextLine();

        LibraryItem bookToBorrow = library.search(title, author, "undo");

        if (bookToBorrow == null) {
            System.out.println("Book is available or not found!");
            return;
        }

        BorrowCommand borrowCommand = new BorrowCommand(bookToBorrow);
        borrowCommand.undo();
    }

    private void showHistory() {
        library.userHistory(email);
    }
}
