import java.util.ArrayList;
import java.util.List;

import zad5.Student;

public class zad20 {
    public static void main(String[] args){

        List<Student> students = List.of(
                new Student("Grzegorz", 65),
                new Student("Brzeczyszczykiewicz", 28),
                new Student("Grzeszczyrzegoszyce", 53),
                new Student("Powiat", 50),
                new Student("Łękołody", 99)
        );

        List<String> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getPoints() >= 51) {
                String name = student.getName().toUpperCase();
                result.add(name);
            }
        }

        List<String> resultStream = students.stream()
                .filter(stud -> stud.getPoints() > 50)
                .map(stud -> stud.getName().toUpperCase())
                .toList();

        System.out.println(result);
        System.out.println(resultStream);

        // Wersja strumieniowa jest czytelniejsza, ponieważ pozwala po kolei prześledzić
        // podjęte w oczyszczaniu i transformacji danych kroki

    }
}
