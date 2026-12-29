package zad14;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args){
        List<Product> productsOfSociety = List.of(
                new Product("The Joker", 2348.09),
                new Product("Stanislaw Wokulski", 10000.00),
                new Product("Horus Lupercal", 40000.40)
        );

        Optional<Product> cheapest = productsOfSociety.stream()
                .min((prod1, prod2) ->
                        Double.compare(prod1.getPrice(), prod2.getPrice()));
        Optional<Product> mostExpensive = productsOfSociety.stream()
                .max((prod1, prod2) ->
                        Double.compare(prod1.getPrice(), prod2.getPrice()));

        System.out.println(cheapest);
        System.out.println(mostExpensive);
    }
}
