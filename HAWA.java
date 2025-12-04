import java.util.Scanner;

/**
 * Write a description of class HAWA here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    

public class HAWA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String more = "y";

        System.out.println("=== Fixed Deposit Calculator ===");

        while (more.equalsIgnoreCase("y")) {
            
            System.out.print("Enter deposit amount (Rs.): ");
            double P = sc.nextDouble();

            System.out.print("Enter annual interest rate (%) [8-12]: ");
            double annualRate = sc.nextDouble();

            System.out.print("Enter duration in years: ");
            int years = sc.nextInt();

        
            double monthlyRate = annualRate / 12 / 100;   
            int months = years * 12;

            
            double A = P * Math.pow(1 + monthlyRate, months);

            
            double feeRate = 0.005;  
            double fee = A * feeRate;

            double finalAmount = A - fee;

            
            System.out.println("Maturity Amount (before fee): Rs." + String.format("%.2f", A));
            System.out.println("Processing Fee (0.5%): Rs." + String.format("%.2f", fee));
            System.out.println("Final Amount received: Rs." + String.format("%.2f", finalAmount));

            
            System.out.print("Do you want to calculate another FD? (y/n): ");
            more = sc.next();
            System.out.println();
        }

        System.out.println("Thank you for using the Fixed Deposit Calculator!");
    }
}
