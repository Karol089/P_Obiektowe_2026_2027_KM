package zad1;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        System.out.println("Podaj liczbę do przekonwertowania: ");
        Scanner keyboard = new Scanner(System.in);
        String myInputS = keyboard.nextLine();

        try {
            int myInput = Integer.parseInt(myInputS);
            System.out.printf("Liczba %d zostala przekonwertowana.\n", myInput);
        } catch (NumberFormatException exception) {
            System.out.println("Podany typ danych nie moze byc przekonwertowany na int.");
        }
    }
}
