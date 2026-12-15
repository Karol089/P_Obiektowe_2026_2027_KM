package zad13;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            loadConfiguration("configuration.txt");
        } catch (ConfigurationException exception) {
            System.out.println(exception.getMessage());
            System.out.println(exception.getCause());
        }

    }

    public static void loadConfiguration(String path) throws ConfigurationException {
        try(BufferedReader reader = new BufferedReader(new FileReader(path))){
            String line;
            System.out.print("Loading configuration...\nConfiguration loaded\nParameters:\n");
            while((line = reader.readLine()) != null){
                System.out.print(line);
            }
        } catch (IOException exception){
            throw new ConfigurationException(exception.getMessage(), exception.getCause());
        }
    }
}