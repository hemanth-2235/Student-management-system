package service;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;
import model.Student;
import repository.StudentRepository;

public class StudentServiceImpl implements StudentService {

    private StudentRepository repository = new StudentRepository();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void addStudent() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Branch : ");
        String branch = sc.nextLine();

        System.out.print("Enter Year : ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();

        System.out.print("Enter Marks : ");
        int marks = sc.nextInt();

        String grade = calculateGrade(marks);

        Student student = new Student(
                id,
                name,
                branch,
                year,
                email,
                phone,
                marks,
                0,
                grade
        );

        repository.getStudents().add(student);
        repository.getStudentMap().put(id, student);

        System.out.println("\nStudent Added Successfully.\n");
    }

    @Override
    public void displayStudents() {

        ArrayList<Student> students = repository.getStudents();

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    @Override
    public void searchStudent() {

        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();

        Student student = repository.getStudentMap().get(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student Not Found.");
        }
    }

    @Override
    public void updateStudent() {

        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        Student student = repository.getStudentMap().get(id);

        if (student != null) {

            System.out.print("Enter New Name : ");
            student.setName(sc.nextLine());

            System.out.print("Enter New Marks : ");
            int newMarks = sc.nextInt();

            student.setMarks(newMarks);
            student.setGrade(calculateGrade(newMarks));

            System.out.println("Student Updated Successfully.");

        } else {

            System.out.println("Student Not Found.");
        }
    }

    @Override
    public void deleteStudent() {

        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();

        ArrayList<Student> students = repository.getStudents();

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {

                students.remove(i);
                repository.getStudentMap().remove(id);

                System.out.println("Student Deleted Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    @Override
    public void markAttendance() {

        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();

        Student student = repository.getStudentMap().get(id);

        if (student != null) {

            System.out.print("Enter Attendance Percentage (0-100): ");
            int attendance = sc.nextInt();

            if (attendance < 0 || attendance > 100) {
                System.out.println("Invalid Attendance Percentage.");
                return;
            }

            student.setAttendance(attendance);

            System.out.println("Attendance Updated Successfully.");

        } else {

            System.out.println("Student Not Found.");
        }
    }

    private String calculateGrade(int marks) {

        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "F";
    }

    @Override
    public void sortStudents() {

        ArrayList<Student> students = repository.getStudents();

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        System.out.println("\nSort By:");
        System.out.println("1. Marks (High to Low)");
        System.out.println("2. Name (A-Z)");
        System.out.println("3. Student ID (Ascending)");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                students.sort((s1, s2) -> Integer.compare(s2.getMarks(), s1.getMarks()));
                System.out.println("Students Sorted by Marks.");
                break;

            case 2:
                students.sort((s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));
                System.out.println("Students Sorted by Name.");
                break;

            case 3:
                students.sort((s1, s2) -> Integer.compare(s1.getId(), s2.getId()));
                System.out.println("Students Sorted by ID.");
                break;

            default:
                System.out.println("Invalid Choice.");
                return;
        }

        System.out.println("\nSorted Student List:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
    @Override
public void displayTopper() {

    ArrayList<Student> students = repository.getStudents();

    if (students.isEmpty()) {
        System.out.println("No Students Found.");
        return;
    }

    PriorityQueue<Student> pq = new PriorityQueue<>(
            (s1, s2) -> Integer.compare(s2.getMarks(), s1.getMarks())
    );

    pq.addAll(students);

    System.out.println("\n===== TOPPER DETAILS =====");
    System.out.println(pq.peek());
}
}