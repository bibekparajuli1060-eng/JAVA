import java.util.Scanner;

/**
 * Write a description of class HAHAHAH here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class FixedDepositNIB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice = 'y';

        while(choice == 'y' || choice == 'Y') {
            System.out.print("Deposit (≥1000): "); 
            double p = sc.nextDouble();
            if(p < 1000) continue;

            System.out.print("Interest Rate (8-12%): "); 
            double r = sc.nextDouble();
            if(r < 8 || r > 12) continue;

            System.out.print("Duration in years (≤5): "); 
            int y = sc.nextInt();
            if(y <= 0 || y > 5) continue;

            double fee = p * 0.005, net = p - fee;
            double amount = net * Math.pow(1 + r/100/12, 12*y);

            System.out.println("Net Deposit: " + net + ", Maturity: " + amount);
            System.out.print("Another FD? (y/n): ");
            choice = sc.next().charAt(0);
        }
        System.out.println("Thank you!");
    }
}
