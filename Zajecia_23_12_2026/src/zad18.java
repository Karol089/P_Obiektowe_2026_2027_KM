import zad5.Student;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class zad18 {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("War", 123456),
                new Student("Death", 234567),
                new Student("Pestilence", 345678),
                new Student("Greg", 123456)
        );
        // i was to lazy to make another student class
        // pleas pretend points are and index number

        Map<Integer, Student> studMap = students.stream()
                .distinct()
                .collect(Collectors.toMap(
                        Student::getPoints,
                        Function.identity()
                ));

        System.out.println(studMap);
    }
}
