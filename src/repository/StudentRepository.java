package repository;

import java.util.ArrayList;
import java.util.HashMap;
import model.Student;

public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    public HashMap<Integer, Student> getStudentMap() {
        return studentMap;
    }
}