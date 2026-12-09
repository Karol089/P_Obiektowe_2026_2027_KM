package zad5;

public class BankAccount {
    private double saldo = 0.0;

    public BankAccount(double saldo) {
        if(saldo > 0) {
            this.saldo = saldo;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void withdraw (double amount) throws IllegalArgumentException, InsufficientFundsException {
        if(amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        if(amount > this.saldo){
            throw new InsufficientFundsException("Your account lacks %.2f PLN for this operation.".formatted(
                    amount - this.saldo
            ));
        }
        this.saldo -= amount;
    }
}
