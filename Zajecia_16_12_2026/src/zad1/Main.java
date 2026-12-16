package zad1;

public class Main {
    public static void main(String[] args) {
        Box<String> strs = new Box<>();
        Box<Integer> ints = new Box<>();
        Box<Double> doubles = new Box<>();

        strs.setValue("Ala ma kota");
        System.out.println(strs.getValue());

        ints.setValue(12);
        System.out.println(ints.getValue());

        doubles.setValue(13.5);
        System.out.println(doubles.getValue());

        //ints.setValue("Error"); // Błąd na poziomie kompilacji
    }
}