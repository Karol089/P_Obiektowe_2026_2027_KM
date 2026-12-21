import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

public class zad13 {
    public static void main(String[] args){
        Map<String, Double> products = new HashMap<>();
        products.put("Carrots", 3.20);
        products.put("Car", 22000.00);
        products.put("Jet engine", 35000.00);
        products.put("4GB RAM", 99999.99);

        for(Map.Entry<String, Double> product : products.entrySet()){
            System.out.printf("%s --> %.2f\n", product.getKey(), product.getValue());
        }

        System.out.println("\nNajdroższy produkt to: " + findMaxPrice(products));

    }

    public static String findMaxPrice(Map<String, Double> products){
        Map.Entry<String, Double> max = new AbstractMap.SimpleEntry<String, Double>("Temp", 0.0);
        for(Map.Entry<String, Double> product : products.entrySet()){
            if(product.getValue() > max.getValue()){
                max = product;
            }
        }
        return max.getKey();
    }
}
