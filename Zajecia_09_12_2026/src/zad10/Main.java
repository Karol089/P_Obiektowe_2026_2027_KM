package zad10;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            printFile("src/zad10/data.txt");

            System.out.println("\n");

            printFile("data.txt");
        } catch (IOException exception){
            System.out.println("Błąd odczytu pliku: " + exception.getMessage());
        }
    }

    public static void printFile(String path) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(path));
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException exception) {
            throw exception;
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
}