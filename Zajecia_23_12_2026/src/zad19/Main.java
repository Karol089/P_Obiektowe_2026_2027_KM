package zad19;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("Sleep Deprived", "A", 67),
                new Student("Worn out", "A", 55),
                new Student("Had Coffee", "B", 70),
                new Student("Overslept", "C", 0)
        );

        Map<String, List<Student>> byGroup = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));

        System.out.println(byGroup);
    }
}
