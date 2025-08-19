package models;


public class Main {
    public static ConnectDB db = new ConnectDB();
    public static void main(String[] args) {
        db.connect();
        LogIn logIn = new LogIn();
        logIn.welcome();
    }
}
