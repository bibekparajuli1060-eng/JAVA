import java.util.Scanner;

/**
 * Write a description of class discount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own
public class SellingPrice
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        float mp, sp;     
        char category;   
        float discount = 0;

        System.out.print("Enter the marked price: ");
        mp = sc.nextFloat();

        System.out.print("Enter the category (A/B/C): ");
        category = sc.next().charAt(0);
        if (category == 'A' || category == 'a') {
            discount = 0.10f;   
        }
        else if (category == 'B' || category == 'b') {
            discount = 0.20f;   
        }
        else if (category == 'C' || category == 'c') {
            discount = 0.30f;   
        }
        else {
            System.out.println("Invalid category!");
            return;   
        }
        sp = mp - (mp * discount);

        System.out.println("Selling Price = " + sp);
    }
}
