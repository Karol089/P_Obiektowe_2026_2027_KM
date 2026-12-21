package zad4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Numberbox<Integer> myInt = new Numberbox<>(3);
        Numberbox<Double> myDouble = new Numberbox<>(3.2);
        Numberbox<Long> myLong = new Numberbox<>((long) 53);
        // Numberbox<String> myString = new Numberbox<String>("Ala"); // error
        // java: type argument java.lang.String is not within bounds of type-variable T
        Numberbox[] numbers = {
                myInt,
                myDouble,
                myLong
        };

        for(Numberbox number : numbers){
            System.out.println("Value: " + number.getValue() + "\n"
                            + "Doubled: " + number.doubleValue() + "\n"
                            + "Squared: " + number.square() + "\n"
            );
        }


    }

}