package main;

import java.util.Scanner;
import model.Admin;
import service.StudentService;
import service.StudentServiceImpl;


public class Main {

    public static boolean login() {

    Scanner sc = new Scanner(System.in);
    Admin admin = new Admin();

    int attempts = 3;

    while (attempts > 0) {

        System.out.println("\n==========================");
        System.out.println("     ADMIN LOGIN");
        System.out.println("==========================");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        if (admin.login(username, password)) {

            System.out.println("\nLogin Successful!");
            return true;

        } else {

            attempts--;

            System.out.println("\nInvalid Username or Password.");

            if (attempts > 0) {
                System.out.println("Remaining Attempts : " + attempts);
            }
        }
    }

    System.out.println("\nToo many failed attempts.");
    System.out.println("Application Closed.");

    return false;
}

    public static void main(String[] args) {

        // if (!login()) {
        //     return;
        // }

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentServiceImpl();

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Mark Attendance");
            System.out.println("7. Sort Students");
            System.out.println("8. Display Topper");
            System.out.println("9. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.addStudent();
                    break;

                case 2:
                    service.displayStudents();
                    break;

                case 3:
                    service.searchStudent();
                    break;

                case 4:
                    service.updateStudent();
                    break;

                case 5:
                    service.deleteStudent();
                    break;

                case 6:
                    service.markAttendance();
                    break;

                case 7:
                    service.sortStudents();
                    break;
                case 8:
                    service.displayTopper();
                    break;
                case 9:
                    System.out.println("Thank You.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 9);
    }
}