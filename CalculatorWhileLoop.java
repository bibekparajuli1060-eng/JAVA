import java.util.Scanner;

/**
 * Write a description of class HAHAHA here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CalculatorWhileLoop
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        char choice = 'y';

        while(choice == 'y' || choice == 'Y')
        {
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.println("Choose an operation:");
            System.out.println("+  for Addition");
            System.out.println("-  for Subtraction");
            System.out.println("*  for Multiplication");
            System.out.println("/  for Division");
            System.out.print("Enter your choice: ");
            char op = sc.next().charAt(0);

            double result = 0;

            if(op == '+')
            {
                result = num1 + num2;
                System.out.println("Result = " + result);
            }
            else if(op == '-')
            {
                result = num1 - num2;
                System.out.println("Result = " + result);
            }
            else if(op == '*')
            {
                result = num1 * num2;
                System.out.println("Result = " + result);
            }
            else if(op == '/')
            {
                if(num2 != 0)
                {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                }
                else
                {
                    System.out.println("Division by zero is not allowed!");
                }
            }
            else
            {
                System.out.println("Invalid operator!");
            }

            System.out.print("\nDo you want to continue? (y/n): ");
            choice = sc.next().charAt(0);
        }

        System.out.println("Calculator Program Ended.");
    }
}

