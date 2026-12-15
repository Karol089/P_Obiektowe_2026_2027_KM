package zad12;

public class Main {
    public static void main(String[] args) {
        try (DatabaseConnection dbConnection = new DatabaseConnection()) {
            dbConnection.query();
        }
    }
}