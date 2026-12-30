package zad5;

public class Student {
    private String name;
    private int points;

    public Student(String name, int points) {
        this.name = name;
        this.points = points;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return "%s: %d".formatted(this.name, this.points);
    }

    @Override
    public boolean equals(Object obj) {
        Student student = (Student) obj;

        return this.points == student.points;
    }

    @Override
    public int hashCode() {
        return points*4;
    }
}
