package zad9;

public class Main {
    public static void main(String[] args) {
        int num1 = 3;
        int num2 = 0;
        try {
            System.out.println(num1 / num2);
        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero.");
            // throw exception;
        } finally {
            System.out.println("Proccess has finished.");
        }
    }
}