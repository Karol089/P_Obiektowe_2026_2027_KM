package zad2;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {

        try {
            System.out.println(divide(5, 0));
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
            System.out.println("Second argument cannot be zero.");
        }

    }

    public static int divide(int a, int b) throws ArithmeticException {
        try {
            int result = a / b;
            return result;
        } catch (ArithmeticException exception){
            throw new ArithmeticException("Division impossible with given arguments.");
        }
    }
    // Lepsze byłoby sprawdzenie b != 0, ponieważ pozwala zamknąć walidację na etapie metody i ograniczyć
    // duplikację kodu
}
