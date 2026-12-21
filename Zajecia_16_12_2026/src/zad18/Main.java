package zad18;

import java.util.HashSet;

public class Main {
    public static void main(String[] args){
        Student[] students = {
                new Student(123456, "Szaleniec"),
                new Student(234567, "Chomik"),
                new Student(123456, "Alkoholik")
        };

        HashSet<Student> studentsUnique = new HashSet<>();
        for(Student student : students){
            studentsUnique.add(student);
        }

        System.out.println(studentsUnique.size());
        System.out.println(students[0].equals(students[2]));
    }
}
