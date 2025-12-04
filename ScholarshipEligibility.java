import java.util.Scanner;

/**
 * Write a description of class hello here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own

public class ScholarshipEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter GPA (0.0 - 4.0): ");
        double gpa = scanner.nextDouble();
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Error: GPA must be between 0.0 and 4.0.");
            return;
        }
        System.out.print("Enter Attendance % (0 - 100): ");
        double attendance = scanner.nextDouble();
        if (attendance < 0 || attendance > 100) {
            System.out.println("Error: Attendance must be between 0 and 100.");
            return;
        }
        System.out.print("Enter Attitude score (1 - 10): ");
        int attitude = scanner.nextInt();
        if (attitude < 1 || attitude > 10) {
            System.out.println("Error: Attitude score must be between 1 and 10.");
            return;
        }
        if (gpa >= 3.2) {
            if (attendance > 80) {
                if (attitude < 5) {
                    System.out.println("The student is eligible for the scholarship.");
                } else {
                    System.out.println("The student is NOT eligible: Attitude score too high.");
                }
            } else {
                System.out.println("The student is NOT eligible: Attendance too low.");
            }
        } else {
            System.out.println("The student is NOT eligible: GPA too low.");
        }
    }
}
