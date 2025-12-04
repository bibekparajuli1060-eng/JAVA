import java.util.Scanner;

/**
 * Write a description of class nestedif here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own

public class DivisibleNested
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Nested if structure
        if (num % 3 == 0) {
            if (num % 5 == 0) {
                System.out.println(num + " is divisible by BOTH 3 and 5.");
            } else {
                System.out.println(num + " is divisible by 3 but NOT by 5.");
            }
        } else {
            System.out.println(num + " is NOT divisible by both 3 and 5.");
        }
    }
}
