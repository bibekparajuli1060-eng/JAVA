import java.util.Scanner;

/**
 * Write a description of class no11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own

public class IncomeTaxNepal {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your annual income (NPR): ");
        double income = sc.nextDouble();

        double tax = calculateTax(income);

        System.out.println("Total Income Tax Payable: NPR " + tax);
    }

    public static double calculateTax(double income) {
        double tax;

        if (income <= 500000) {
            tax = income * 0.01;
        }
        else if (income <= 700000) {
            tax = 5000 + (income - 500000) * 0.10;
        }
        else if (income <= 1000000) {
            tax = 15000 + (income - 700000) * 0.20;
        }
        else if (income <= 2000000) {
            tax = 35000 + (income - 1000000) * 0.30;
        }
        else if (income <= 5000000) {
            tax = 335000 + (income - 2000000) * 0.36;
        }
        else {
            tax = 1135000 + (income - 5000000) * 0.39;
        }

        return tax;
    }
}
