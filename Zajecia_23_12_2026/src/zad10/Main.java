package zad10;

import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("Rome", 81),
                new Student("Constantinople", 92),
                new Student("Germany", 1939),
                new Student("Russia", -1),
                new Student("Poland", 37)
        );

        List<String> names = students.stream(
        ).map(Student::getName
        ).toList();

        System.out.println(names);
    }
}
