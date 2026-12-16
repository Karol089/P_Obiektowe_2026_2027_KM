package zad2;

import zad1.Box;

public class Main {
    public static void main(String[] args) {
        Pair<String, Integer> classic = new Pair<>("Wiek", 42);
        Pair<Integer, String> classic_rev = new Pair<>(182, "Wzrost");
        Pair<String, Double> classic_ext = new Pair<>("Pensja", 3600.53);

        System.out.printf("%s: %d\n\n", classic.getKey(), classic.getValue());
        System.out.printf("%d: %s\n\n", classic_rev.getKey(), classic_rev.getValue());
        System.out.printf("%s: %.2f\n\n", classic_ext.getKey(), classic_ext.getValue());
    }
}