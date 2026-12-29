package zad5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("Grzegorz", 23),
                new Student("Brzeczyszczykiewicz", 28),
                new Student("Grzeszczyrzegoszyce", 32),
                new Student("Powiat", 15),
                new Student("Łękołody", 32)
        );

        students = new ArrayList<>(students);

        Comparator<Student> byPoints = (first, second) ->
                Integer.compare(first.getPoints(), second.getPoints());

        Comparator<Student> byName = (first, second) ->
                first.getName().compareTo(second.getName());

        //students.sort(byPoints);
        //students.sort(byPoints.reversed());
        //students.sort(byName);
        students.sort(byPoints.thenComparing(byName));


        printList(students);
    }

    public static void printList(List<Student> students){
        for (Student student : students){
            System.out.print(student + ", ");
        }
        System.out.println();
    }
}
