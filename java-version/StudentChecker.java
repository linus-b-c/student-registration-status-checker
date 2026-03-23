import java.util.Scanner;

public class StudentChecker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter number of registered units: ");
        int units = scanner.nextInt();

        String status;

        if (units > 7) {
            status = "Overload - Approval Required";
        } else {
            status = "Registration Accepted";
        }

        System.out.println("\n===== REGISTRATION SUMMARY =====");
        System.out.println("Student Name: " + studentName);
        System.out.println("Registered Units: " + units);
        System.out.println("Status: " + status);

        scanner.close();
    }
}
