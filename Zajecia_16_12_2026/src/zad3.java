
import java.util.ArrayList;
import java.util.List;

public class zad3 {
    public static void main(String[] args) {
        List<String> strs = new ArrayList<>();
        List<Integer> ints = new ArrayList<>();
        strs.add("Nap");
        strs.add("time");
        strs.add("?");
        try {
            System.out.println(first(strs));
            //System.out.println(first(ints));
        } catch (IllegalArgumentException exception){
            System.out.println("Operation impossible: " + exception.getMessage());
        }

    }

    public static <T> T first(List<T> values) throws IllegalArgumentException {
        if (values.isEmpty()){
            throw new IllegalArgumentException("Provided list is empty");
        }
        return values.get(0);
    }
}
