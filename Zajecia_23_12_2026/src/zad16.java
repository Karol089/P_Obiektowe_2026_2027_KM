import zad5.Student;

import java.util.List;

public class zad16 {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("War", 25),
                new Student("Death", 50),
                new Student("Pestilence", 23),
                new Student("Greg", 82)
        );

        double avgPoints = students.stream()
                .mapToInt(Student::getPoints)
                .average()
                .orElse(0.0);

        System.out.println(avgPoints);
    }
}
