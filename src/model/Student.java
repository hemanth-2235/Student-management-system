package model;

public class Student {

    private int id;
    private String name;
    private String branch;
    private int year;
    private String email;
    private String phone;
    private int marks;
    private int attendance;
    private String grade;

    public Student() {
    }

    public Student(int id, String name, String branch, int year,
                   String email, String phone,
                   int marks, int attendance, String grade) {

        this.id = id;
        this.name = name;
        this.branch = branch;
        this.year = year;
        this.email = email;
        this.phone = phone;
        this.marks = marks;
        this.attendance = attendance;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "ID=" + id +
                ", Name='" + name + '\'' +
                ", Branch='" + branch + '\'' +
                ", Year=" + year +
                ", Email='" + email + '\'' +
                ", Phone='" + phone + '\'' +
                ", Marks=" + marks +
                ", Attendance=" + attendance +
                ", Grade='" + grade + '\'' +
                '}';
    }
}