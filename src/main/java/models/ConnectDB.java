package models;

import java.sql.*;
public class ConnectDB {
    private Connection conn = null;

    public void connect() {
        try {
            String url = "jdbc:sqlite:/Users/zhasik/IdeaProjects/Library/my.db";
            conn = DriverManager.getConnection(url);
            System.out.println("Connection to SQLite has been established.");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }

    public void disconnect() {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Connection to SQLite has been closed.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }

    public void insertData(String tableName, String columns, String values, Object[] parameters) {
        String sql = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + values + ")";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < parameters.length; i++) {
                pstmt.setObject(i + 1, parameters[i]);
            }
            pstmt.executeUpdate();
            System.out.println("Data inserted successfully into " + tableName);
        } catch (SQLException e) {
            System.out.println("Error inserting data: " + e.getMessage());
        }
    }
    public boolean addUser(String tableName, String columns, String values, Object[] parameters) {
        String s = "SELECT * FROM users WHERE email = '" + parameters[2] + "'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(s)) {
            if (rs.next()) {
                return false;
            }
            else{
                String sql = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + values + ")";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    for (int i = 0; i < parameters.length; i++) {
                        pstmt.setObject(i + 1, parameters[i]);
                    }
                    pstmt.executeUpdate();
                    System.out.println("Data inserted successfully into " + tableName);
                } catch (SQLException e) {
                    System.out.println("Error inserting data: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
        return true;
    }

    public void selectData(String table, String column, String in) {
        String s = "SELECT * FROM " + table + " WHERE " + column + " = '" + in + "'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(s)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            int idx = getColumnIndex(metaData,column);
            if(rs.getObject(idx)==null){
                System.out.println("Incorrect");
            }

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + ": " + rs.getObject(i) + " | ");
                }
                System.out.println();
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
    }

    public void displayHistory(String table, String column, String in) {
        String s = "SELECT * FROM " + table + " WHERE " + column + " = '" + in + "'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(s)) {
            if(rs.next()){
                System.out.println(rs.getString(5));
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
    }

    public LibraryItem selectBook(String title, String author, String met) {
        String s = "SELECT * FROM books WHERE title = '" + title + "'" + " AND author = '" + author + "'";
        LibraryItem item = null;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(s)) {
            if (rs.next()) {
                int year = rs.getInt(4);
                if(rs.getString(5).equals("false") && met.equals("execute")){
                    return item;
                }
                else if(rs.getString(5).equals("true") && met.equals("undo")){
                    return item;
                }

                item = LibraryItemFactory.createItem("book", title, author, year);
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
        return item;
    }
    public boolean selectUser(String email, String pass) {
        String s = "SELECT * FROM users WHERE email = '" + email + "'" + " AND password = '" + pass + "'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(s)) {
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
        return false;
    }

    public void deleteData(String tableName,String column, String author, String in, String inauthor) {
        String sql = "DELETE FROM " + tableName + " WHERE " + column + " = '" + in + "'" + " AND " + author + " = " + inauthor;
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int affectedRows = pstmt.executeUpdate();
            if(affectedRows <= 0){
                System.out.println("Incorrect");
            }
            else {
                System.out.println(affectedRows + " rows deleted from " + tableName);
            }
        } catch (SQLException e) {
            System.out.println("Error deleting data: " + e.getMessage());
        }
    }
    public void updateAv(String tableName, String title, String author, String is) {
        String sql = "UPDATE " + tableName + " SET isAvailable = '" + is + "' WHERE title = '" + title + "' AND author = '" + author + "'";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int rowsUpdated = pstmt.executeUpdate();
            System.out.println(rowsUpdated + " row(s) updated in " + tableName);
        } catch (SQLException e) {
            System.out.println("Error updating data: " + e.getMessage());
        }
    }
    public boolean updateUser(String email, String title, String author, String met) {
        String sql = "UPDATE users SET history = ?" +  " WHERE email = '" + email + "'";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE email = '" + email + "'");
            String s = rs.getString(5);
            if(met.equals("execute")) {
                s += title + "(" + author + "), ";
                pstmt.setString(1, s);
            }
            else{
                if(!s.contains(title + "(" + author + ")")){
                    System.out.println("You aren't have this book!!!");
                    return false;
                }
                String[] arr = s.split(", ");
                String s1 = "";
                for(int i = 0; i<arr.length; i++){
                    if(!arr[i].equals(title + "(" + author + ")")){
                        s1+=arr[i] + ", ";
                    }
                }
                System.out.println(s1);
                pstmt.setString(1,s1);
            }
            int rowsUpdated = pstmt.executeUpdate();
            System.out.println(rowsUpdated + " row(s) updated in users");
        } catch (SQLException e) {
            System.out.println("Error updating data: " + e.getMessage());
        }
        return true;
    }


    int getColumnIndex(ResultSetMetaData metaData, String columnName) throws SQLException {
        int columnCount = metaData.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            if (metaData.getColumnName(i).equalsIgnoreCase(columnName)) {
                return i;
            }
        }
        return -1;
    }

    public void all(String table){
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + table)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + ": " + rs.getObject(i) + " | ");
                }
                System.out.println();
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
    }

    public void notifySystem(){
        NotificationSystem system = new EmailNotificationAdapter(new EmailNotificationSystem());
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
            while (rs.next()) {
                system.notifyMember(rs.getString(4),"Notification");
            }
        } catch (SQLException e) {
            System.out.println("Error selecting data: " + e.getMessage());
        }
    }
}