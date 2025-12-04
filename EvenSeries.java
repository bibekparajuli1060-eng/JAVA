
/**
 * Write a description of class FORLOOP here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    public class EvenSeries
{
    public static void main(String[] args)
    {
        int i;
        System.out.println("Series usiNG:");
        for(i = 1; i <= 10; i++)
        {
            System.out.print((2 * i) + " ");
        }

        System.out.println(); 
        System.out.println("\nSeries using WHILE loop:");
        i = 1;
        while(i <= 10)
        {
            System.out.print((2 * i) + " ");
            i++;
        }

        System.out.println(); 
        System.out.println("\nSeries using DO-WHILE loop:");
        i = 1;
        do
        {
            System.out.print((2 * i) + " ");
            i++;
        }
        while(i <= 10);
    }
}

    