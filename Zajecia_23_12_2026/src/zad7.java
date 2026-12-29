import jdk.dynalink.Operation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;

public class zad7 {
    public static void main(String args[]){

        //Consumer<String> printOut = text -> System.out.println(text);
        Consumer<String> printOut = System.out::println;

        //Function<String, Integer> len = text -> text.length();
        Function<String, Integer> len = String::length;

        //Function<String, Integer> toInt = text -> Integer.parseInt(text);
        Function<String, Integer> toInt = Integer::parseInt;

        //Supplier<ArrayList<String>> ArrListFactory = () -> new ArrayList<String>();
        Supplier<ArrayList<String>> ArrListFactory = ArrayList<String>::new;

        //BiPredicate<Integer, Integer> compareInts = (a, b) -> a.equals(b);
        BiPredicate<Integer, Integer> compareInts = Integer::equals;

    }
}
