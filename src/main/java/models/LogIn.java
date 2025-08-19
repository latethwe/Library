package models;

import java.util.Scanner;

public class LogIn {
    public void welcome(){
        System.out.println("--------Welcome to the Library Management System--------");
        login();
    }
    public void login(){
        while (true) {
            System.out.println("--------Choose one--------");
            System.out.println("1) Log in as Admin");
            System.out.println("2) Log in as User");
            System.out.println("3) exit");
            Scanner input = new Scanner(System.in);
            switch (input.nextInt()) {
                case 1:
                    AdminInterface adminInterface = new AdminInterface();
                    adminInterface.welcome();
                    break;
                case 2:
                    UserInterface userInterface = new UserInterface();
                    userInterface.welcome();
                    break;
                case 3:
                    Main.db.disconnect();
                    System.exit(0);
                default:
                    System.out.println("Please enter a valid option");
                    login();
            }
        }
    }
}