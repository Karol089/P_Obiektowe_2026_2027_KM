
public class zad5 {
    public static void main(String[] args) {
        System.out.println(max(3, 6) + "\n");
        System.out.println(max("Ala", "ALA") + "\n");
    }

    public static <T extends Comparable<T>> T max(T first, T second){
        if(second.compareTo(first) > 0){
            return second;
        }
        return first;
    }
}