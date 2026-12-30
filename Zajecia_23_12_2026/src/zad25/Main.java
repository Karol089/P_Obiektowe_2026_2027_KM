package zad25;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){

        List<Product> products = List.of(
                new Product("Coffee", "Food", 10.99),
                new Product("Pasta", "Food", 15.99),
                new Product("Cubboard", "Furniture", 150.99),
                new Product("Bed", "Furniture", 534.00),
                new Product("RJ45 Cable", "IT", 9.99),
                new Product("Buisness Laptop", "IT", 3410.99),
                new Product("T-shirt", "Clothes", 19.99),
                new Product("Jeans", "Clothes", 99.99),
                new Product("Shoes", "Clothes", 129.99),
                new Product("Cooper Wire", "Electrical", 20.00),
                new Product("Light Switch", "Electrical", 20.99),
                new Product("Carrots", "Food", 3.99),
                new Product("Apples", "Food", 4.99),
                new Product("Potatoes", "Food", 2.99),
                new Product("Headphones", "IT", 29.99)
        );

        products.get(12).setAvailable();
        products.get(5).setAvailable();

        // 1
        List<Product> available = products.stream()
                .filter(Product::isAvailable)
                .toList();

        System.out.println(available + "\n");

        // 2
        List<Product> expensvie = products.stream()
                .filter(prod -> prod.getPrice() > 100.00)
                .toList();

        System.out.println(expensvie + "\n");

        // 3
        Comparator<Product> byPrice = (a, b) ->
                Double.compare(a.getPrice(), b.getPrice());
        List<Product> sortedPrice = new ArrayList<>(products);
        sortedPrice.sort(byPrice);

        System.out.println(sortedPrice.reversed() + "\n");

        // 4
        List<String> prodNames = products.stream()
                .map(Product::getName)
                .toList();

        System.out.println(prodNames + "\n");

        // 5
        Product mostExp = products.stream()
                .max(byPrice)
                .orElse(null);

        System.out.println(mostExp + "\n");

        // 6
        double avgPrice = products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);

        System.out.printf("%.2f\n\n", avgPrice);

        // 7
        boolean isCheaper10 = products.stream()
                .mapToDouble(Product::getPrice)
                .min().orElse(0.0) < 10.00;

        System.out.println(isCheaper10 + "\n");

        // 8
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.
                        groupingBy(Product::getCategory
                ));
        System.out.println(grouped + "\n");

        // 9
        Map<Integer, Product> idMap = products.stream()
                .collect(Collectors.toMap(
                        Product::getId,
                        Function.identity()
                ));

        System.out.println(idMap + "\n");

        // 10
        String joinedNames = products.stream()
                .map(Product::getName)
                .collect(Collectors.joining(", "));

        System.out.println(joinedNames + "\n");
    }
}
