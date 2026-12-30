package zad19;

public class Student {
    private String name;
    private String group;
    private int points;

    public Student(String name, String group, int points) {
        this.name = name;
        this.group = group;
        this.points = points;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return "Student: %s, Score: %d, Group: %s".formatted(
                this.name, this.points, this.group
        );
    }
}
