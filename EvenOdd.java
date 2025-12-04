import java.util.Scanner;

/**
 * Write a description of class oddeven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

    // instance variables - replace the example below with your own
    
 public class EvenOdd
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is EVEN.");
        } else {
            System.out.println(num + " is ODD.");
        }
    }
}
