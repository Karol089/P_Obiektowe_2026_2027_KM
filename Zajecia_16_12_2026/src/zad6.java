
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class zad6 {
    public static void main(String[] args) {
        //double[] doubles = {1.1, 2.3, 4.5, 6.2};
        List<Integer> myInts = Arrays.asList(1, 2, 4, 6);
        List<Double> myDoubles = Arrays.asList(1.1, 2.3, 4.5, 6.2);

        System.out.println("Sum of ints: " + (int) sum(myInts) + "\n");
        System.out.println("Sum of doubles: " + sum(myDoubles));
    }

    public static double sum(List<? extends Number> values) {
        double sum = 0.0;
        for(Number number : values){
            sum += number.doubleValue();
        }
        //values.add(3);
        // java: incompatible types: int cannot be converted to capture#1 of ? extends java.lang.Number
        // Nie możemy określić rzeczywistego typu listy, więc dodawanie elementów nie
        // jest bezpieczne
        return sum;
    }
}
