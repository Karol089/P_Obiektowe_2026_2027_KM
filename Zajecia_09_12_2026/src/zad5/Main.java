package zad5;

public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(400.00);
        double[] amounts = {300.00, 500.00, -100.00};

        for(double amount : amounts){
            try {
                account1.withdraw(amount);
                System.out.println(account1.getSaldo() + "\n");
            } catch (IllegalArgumentException | InsufficientFundsException exception) {
                System.out.printf("Incorrect value:\n%s\n\n", exception.getMessage());
            }
        }
        // Za mała ilość środków na koncie jest oczekiwanym zdarzeniem w domenie, podczas gdy ujemna wartość jest
        // naruszeniem logiki pola. Stąp dwa różne wyjątki poprawiają czytelność.
    }
}