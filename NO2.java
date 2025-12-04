import java.util.Scanner;

/**
 * Write a description of class NO2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NO2
{
    // instance variables - replace the example below with your own
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your grade: ");
        int grade = input.nextInt();

        // Ternary operator to determine pass or fail
        String result = (grade >= 40) ? "Pass" : "Fail";

        System.out.println("Result: " + result);

        input.close();
    
}
   }
