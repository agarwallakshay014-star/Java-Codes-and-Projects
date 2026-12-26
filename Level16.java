import java.util.*;

public class Level16
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Course: ");
        String Course = sc.nextLine();

        System.out.print("Enter your Fees: ");
        Double fees = sc.nextDouble();

        System.out.println("Name is: "+name);
        System.out.println("Course is: "+Course);
        System.out.println("fees is: "+fees);
    }
}