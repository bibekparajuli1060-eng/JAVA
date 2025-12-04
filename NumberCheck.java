import java.util.Scanner;

/**
 * Write a description of class positivenegative here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own

public class NumberCheck
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println(num + " is POSITIVE.");
        }
        else if (num < 0) {
            System.out.println(num + " is NEGATIVE.");
        }
        else {
            System.out.println("The number is ZERO.");
        }
    }
}

