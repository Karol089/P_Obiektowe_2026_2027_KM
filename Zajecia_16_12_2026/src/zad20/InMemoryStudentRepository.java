package zad20;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStudentRepository implements Repository<Integer, Student> {
    private Map<Integer, Student> Students;

    public InMemoryStudentRepository() {
        Students = new HashMap<Integer, Student>();
    }

    public InMemoryStudentRepository(Map<Integer, Student> students) {
        if(students != null){
            Students = new HashMap<Integer, Student>(students);
        } else {
            Students = new HashMap<Integer, Student>();
        }
    }

    @Override
    public void save(Student student) {
        if(student != null) {
            Students.put(student.getIndex(), student);
        }
    }

    @Override
    public Student findById(Integer id) {
        return Students.get(id);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<Student>(Students.values());
    }
}
