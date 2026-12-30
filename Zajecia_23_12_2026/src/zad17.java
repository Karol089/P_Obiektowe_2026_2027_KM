import zad5.Student;

import java.util.List;

public class zad17 {

    public static void main(String[] args){
        List<Student> students = List.of(
                new Student("War", 25),
                new Student("Death", 50),
                new Student("Pestilence", 23),
                new Student("Greg", 82)
        );

        long passCount = students.stream()
                .filter(a -> a.getPoints() > 50)
                .count();
        long failCount = students.stream()
                .filter(a -> a.getPoints() < 51)
                .count();

        System.out.printf("Exam passed by %d students.\nExam failed by %d students.\n",
                passCount, failCount);
    }
}
