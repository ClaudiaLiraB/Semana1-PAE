package ni.edu.uam.sesion3.dao;

import ni.edu.uam.sesion3.models.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private List<Student> students;
    public StudentDAO() {
        students = new ArrayList<Student>();
    }

    public void add(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return students;
    }
    public double getAverageGrade() {
        return students.stream().mapToDouble(Student::getGrade).average().getAsDouble();

    }
}
