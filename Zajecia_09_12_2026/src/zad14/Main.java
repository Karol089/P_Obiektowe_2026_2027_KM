package zad14;

public class Main {
    public static void main(String[] args) {
        String testStr = "txt";
        try {
            readNumber(testStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Convertion error occured \nInput string must represent a number");
        }
    }

    public static int readNumber(String text) throws IllegalArgumentException {
        try {
            return Integer.parseInt(text);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
}