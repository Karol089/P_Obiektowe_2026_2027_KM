package zad1;

public class Main {
    public static void main(String[] args) {
        double n1 = 2.3;
        double n2 = 3.4;
        MathOperation sum = (a, b) -> a + b;
        MathOperation diff = (a, b) -> a - b;
        MathOperation prod = (a, b) -> a * b;
        MathOperation div = (a, b) -> a / b;

        /*System.out.println(sum.calculate(n1, n2) + "\n");
        System.out.println(diff.calculate(n1, n2) + "\n");
        System.out.println(prod.calculate(n1, n2) + "\n");
        System.out.println(div.calculate(n1, n2) + "\n");*/

        System.out.println(MathOperation.calculate2(n1, n2, sum));
    }
}