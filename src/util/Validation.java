package util;

public class Validation {

    // Name should contain only letters and spaces
    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z ]+");
    }

    // Email should end with @gmail.com
    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }

    // Phone number should contain exactly 10 digits
    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    // Marks should be between 0 and 100
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
}