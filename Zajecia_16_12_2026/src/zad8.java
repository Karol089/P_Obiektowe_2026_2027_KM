
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class zad8 {
    public static void main(String[] args) {
        List<Integer> testInts = Arrays.asList(1, 2, 3);
        List<Double> testDoubles = Arrays.asList(1.5, 2.2, 3.4);

        List<Number> testResult = merge(testInts, testDoubles);
        System.out.println(testResult);
    }

    public static <T> List<T> merge(List<? extends T> first, List<? extends T> second){
        List<T> result = new ArrayList<>();
        for(T element : first) {
            result.add(element);
        }
        for(T element : second) {
            result.add(element);
        }
        return result;
    }
}
