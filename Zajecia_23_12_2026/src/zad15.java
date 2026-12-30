import java.util.List;
import java.util.Optional;

public class zad15 {
    public static void main(String[] args){
        List<Integer> valuesInt = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> valuesStr = List.of(
                "Good", "Morning", "I", "Just", "Woke", "Up",
                "Oh", "Well", "Lets", "Get", "These", "Tasks", "Done"
        );

        Integer intSum = valuesInt.stream().
                reduce(0, Integer::sum);
        Integer intProd = valuesInt.stream().
                reduce(1, (a, b) -> a * b);
        Optional<String> longestWord = valuesStr.stream()
                .filter(word -> !word.isBlank())
                .max((a, b) -> Integer.compare(a.length(), b.length()));

        System.out.printf("Sum of integeres: %d\nProduct of integers: %d\nLongest word: %s\n",
                intSum, intProd, longestWord.get());
    }
}
