package zad20;

import java.util.List;

public class Main {
    public static void main(String[] args){
        Repository<Integer, Student> studentsRep = new InMemoryStudentRepository();

        Student[] students = {
                new Student(123456, "Lancelot"),
                new Student(234567, "Arthur"),
                new Student(123456, "Gallahad")
        };

        for (Student student : students){
            studentsRep.save(student);
        }

        System.out.println(studentsRep.findById(123456));

        List<Student> studentsList = studentsRep.findAll();

        for(Student student : studentsList){
            System.out.println(student);
        }
    }
}
