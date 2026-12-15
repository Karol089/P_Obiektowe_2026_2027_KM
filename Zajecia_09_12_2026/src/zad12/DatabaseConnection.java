package zad12;

public class DatabaseConnection implements AutoCloseable {
    public DatabaseConnection() {
        System.out.println("Connection established");
    }

    public void query(){
        System.out.println("Running query...");
    }

    @Override
    public void close() {
        System.out.println("Connection closed");
    }
}
