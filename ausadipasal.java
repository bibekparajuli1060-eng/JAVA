import java.util.*;

/**
 * Write a description of class ausadipasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ausadipasal
{
    public static void main(String[] args){
    String name;
    String medicinename;
    int price;
    int dose;
    int stock;
 Scanner sc = new Scanner(System.in);
System.out.println("Please enter your name:");name = sc.nextLine();

System.out.println("Please enter your Desired medicine:");medicinename = sc.nextLine();

System.out.println("Please enter your medicine price:");price = sc.nextInt();

System.out.println("Please enter your desired medicine dose:");dose = sc.nextInt();

if(dose > 500) {
    System.out.println("Sorry this medicine cannot be prescribed");
} else {
    System.out.println("The prescription is ready");
    System.out.println("Full name: " + name);
    System.out.println("Medicine name: " + medicinename);
    System.out.println("Price: " + price);
}
    }
}