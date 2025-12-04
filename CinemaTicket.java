import java.util.Scanner;

/**
 * Write a description of class no12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own
public class CinemaTicket {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== XFX Cinema Ticket System ===");

        // 1. Movie Language
        System.out.println("Select Movie Language:");
        System.out.println("1. English\n2. Nepali\n3. Hindi");
        System.out.print("Enter choice (1-3): ");
        int langChoice = sc.nextInt();

        double basePrice = 0;

        switch(langChoice) {
            case 1: basePrice = 350; break;  // English movie
            case 2: basePrice = 250; break;  // Nepali movie
            case 3: basePrice = 300; break;  // Hindi movie
            default:
                System.out.println("Invalid choice! Exiting...");
                return;
        }

        // 2. Age Group
        System.out.println("Select Age Group:");
        System.out.println("1. Child (<12)\n2. Adult (12-59)\n3. Senior (60+)");
        System.out.print("Enter choice (1-3): ");
        int ageChoice = sc.nextInt();

        double ageDiscount = 0;

        switch(ageChoice) {
            case 1: ageDiscount = 0.40; break; // 40% off for children
            case 2: ageDiscount = 0.00; break; // No discount
            case 3: ageDiscount = 0.30; break; // 30% off for seniors
            default:
                System.out.println("Invalid choice! Exiting...");
                return;
        }

        // 3. Student Discount
        System.out.print("Are you a student? (yes/no): ");
        String student = sc.next().toLowerCase();

        double studentDiscount = 0;
        if (student.equals("yes")) {
            studentDiscount = 0.20; // additional 20% discount
        }

        // 4. Festival Discount
        System.out.print("Is there a festival today? (yes/no): ");
        String festival = sc.next().toLowerCase();

        double festivalDiscount = 0;
        if (festival.equals("yes")) {
            festivalDiscount = 0.10; // extra 10% off
        }

        // Final Calculation
        double totalDiscount = ageDiscount + studentDiscount + festivalDiscount;

        // prevent discount > 70%
        if (totalDiscount > 0.70) {
            totalDiscount = 0.70;
        }

        double finalPrice = basePrice - (basePrice * totalDiscount);

        System.out.println("\n==== Ticket Summary ====");
        System.out.println("Base Ticket Price: NPR " + basePrice);
        System.out.println("Total Discount: " + (totalDiscount * 100) + "%");
        System.out.println("Final Price to Pay: NPR " + finalPrice);
    }
}
