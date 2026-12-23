package zad1;

@FunctionalInterface
public interface MathOperation {
    double calculate(double a, double b);

    public static double calculate2(double a, double b, MathOperation operation){
        return operation.calculate(a, b);
    }
}
