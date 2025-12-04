import java.util.Scanner;

/**
 * Write a description of class selling here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    // instance variables - replace the example below with your own

public class SellingPriceSwitch
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        float mp, sp;     // marked price and selling price
        char category;    // item category
        float discount = 0;

        System.out.print("Enter the marked price: ");
        mp = sc.nextFloat();

        System.out.print("Enter the category (A/B/C): ");
        category = sc.next().charAt(0);

        switch (Character.toUpperCase(category))
        {
            case 'A':
                discount = 0.10f;    
                break;

            case 'B':
                discount = 0.20f;    
                break;

            case 'C':
                discount = 0.30f;    
                break;

            default:
                System.out.println("Invalid category!");
                return;   
        }
        sp = mp - (mp * discount);

        System.out.println("Selling Price = " + sp);
    }
}
