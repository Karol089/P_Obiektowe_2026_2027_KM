package zad3;

public class Main {
    public static void main(String[] args) {
        try {
            checkAge(12);
            System.out.println("Person is an adult.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Person is not an adult.");
            System.out.println(exception.getMessage());
        }
    }

    public static void checkAge(int age) throws IllegalArgumentException {
        if(age < 18){
            throw new IllegalArgumentException("Age under 18.");
        }
    }
}