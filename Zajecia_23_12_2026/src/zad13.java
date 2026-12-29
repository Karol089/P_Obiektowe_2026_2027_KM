import zad5.Student;

import java.util.List;

public class zad13 {
    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("Harry Potter", 68),
                new Student("Hermione Grenger", 100),
                new Student("Ron Weasly", 51)
        );

        boolean any = students.stream()
                .anyMatch(student -> student.getPoints() == 100);
        boolean all = students.stream()
                .allMatch(student -> student.getPoints() > 50);
        boolean none = students.stream()
                .noneMatch(student -> student.getPoints() < 0);

        System.out.printf("%b\n%b\n%b\n\n", any, all, none);
    }
}
